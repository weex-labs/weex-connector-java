package com.weex.connector.client.common;

import com.fasterxml.jackson.databind.JsonNode;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public final class RestTransport {
    private final ClientConfiguration clientConfiguration;
    private final SignatureConfiguration signatureConfiguration;
    private final Map<String, Operation> operations;
    private final HttpClient client;

    public RestTransport(ClientConfiguration clientConfiguration, SignatureConfiguration signatureConfiguration, Map<String, Operation> operations) {
        this.clientConfiguration = clientConfiguration;
        this.signatureConfiguration = signatureConfiguration;
        this.operations = operations;
        this.client = HttpClient.newBuilder().connectTimeout(Duration.ofMillis(clientConfiguration.getTimeoutMillis())).build();
    }

    public ApiResponse execute(String operationId, Map<String, Object> request) {
        Operation operation = operations.get(operationId);
        if (operation == null) { throw new ClientException("Unknown operation: " + operationId); }
        RequestParts requestParts = splitRequest(operation, request == null ? new LinkedHashMap<>() : new LinkedHashMap<>(request));
        return request(operationId, operation, requestParts);
    }

    private RequestParts splitRequest(Operation operation, Map<String, Object> request) {
        Map<String, String> headers = new LinkedHashMap<>(JsonUtils.asStringMap(request.get("headers")));
        if (request.containsKey("query") || request.containsKey("body")) { return new RequestParts(JsonUtils.asMap(request.get("query")), request.get("body"), headers); }
        Map<String, Object> query = new LinkedHashMap<>();
        Map<String, Object> body = new LinkedHashMap<>();
        for (Map.Entry<String, Object> entry : request.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if ("headers".equals(key) || "query".equals(key) || "body".equals(key) || value == null) { continue; }
            if (operation.getBodyFields().contains(key)) { body.put(key, value); }
            else if (operation.getQueryFields().contains(key)) { query.put(key, value); }
            else if (!operation.getBodyFields().isEmpty()) { body.put(key, value); }
            else { query.put(key, value); }
        }
        return new RequestParts(query, body.isEmpty() ? null : body, headers);
    }

    private ApiResponse request(String operationId, Operation operation, RequestParts requestParts) {
        String method = operation.getMethod().toUpperCase(Locale.ROOT);
        if (clientConfiguration.getBaseUrl() == null || clientConfiguration.getBaseUrl().trim().isEmpty()) { throw new ClientException("ClientConfiguration.baseUrl is not set"); }
        String queryString = QueryUtils.buildQuery(requestParts.query);
        String bodyText = requestParts.body == null ? "" : JsonUtils.compactJson(requestParts.body);
        Map<String, String> headers = new LinkedHashMap<>();
        headers.put("Content-Type", "application/json");
        headers.putAll(clientConfiguration.getBaseHeaders());
        headers.putAll(requestParts.headers);
        if (clientConfiguration.getUserAgent() != null && !clientConfiguration.getUserAgent().isEmpty()) { headers.putIfAbsent("User-Agent", clientConfiguration.getUserAgent()); }
        if (operation.isAuth()) {
            if (signatureConfiguration.getApiKey() == null || signatureConfiguration.getApiKey().isEmpty()) { throw new RequiredException("Missing API key for authenticated request"); }
            if (signatureConfiguration.getSecretKey() == null || signatureConfiguration.getSecretKey().isEmpty()) { throw new RequiredException("Missing API secret for authenticated request"); }
            if (signatureConfiguration.getPassphrase() == null || signatureConfiguration.getPassphrase().isEmpty()) { throw new RequiredException("Missing API passphrase for authenticated request"); }
            String timestamp = SignatureUtils.makeTimestamp();
            String signature = SignatureUtils.signRest(signatureConfiguration.getSecretKey(), timestamp, method, operation.getPath(), queryString, bodyText);
            headers.put("ACCESS-KEY", signatureConfiguration.getApiKey());
            headers.put("ACCESS-TIMESTAMP", timestamp);
            headers.put("ACCESS-PASSPHRASE", signatureConfiguration.getPassphrase());
            headers.put("ACCESS-SIGN", signature);
        }
        String url = clientConfiguration.getBaseUrl().replaceAll("/+$", "") + operation.getPath();
        if (!queryString.isEmpty()) { url += "?" + queryString; }
        int attempts = "GET".equals(method) ? 1 + clientConfiguration.getMaxRetries() : 1;
        ApiException last = null;
        for (int attempt = 0; attempt < attempts; attempt++) {
            long started = System.currentTimeMillis();
            HttpRequest.Builder builder = HttpRequest.newBuilder().uri(URI.create(url)).timeout(Duration.ofMillis(clientConfiguration.getTimeoutMillis()));
            headers.forEach(builder::header);
            if ("GET".equals(method)) { builder.GET(); }
            else if (requestParts.body == null) { builder.method(method, HttpRequest.BodyPublishers.noBody()); }
            else { builder.method(method, HttpRequest.BodyPublishers.ofString(bodyText, StandardCharsets.UTF_8)); }
            try {
                HttpResponse<byte[]> response = client.send(builder.build(), HttpResponse.BodyHandlers.ofByteArray());
                String rawBody = response.body() == null ? "" : new String(response.body(), StandardCharsets.UTF_8);
                JsonNode parsed = JsonUtils.parse(rawBody);
                long elapsed = System.currentTimeMillis() - started;
                if (response.statusCode() >= 200 && response.statusCode() < 300) { return new ApiResponse(response.statusCode(), response.headers().map(), parsed, rawBody, elapsed, operationId); }
                if (parsed != null && parsed.isObject() && (parsed.has("code") || parsed.has("msg"))) {
                    throw new ApiBusinessException(parsed.path("msg").asText("HTTP " + response.statusCode()), response.statusCode(), response.headers().map(), rawBody, operationId, parsed.has("code") ? parsed.get("code").asText() : null);
                }
                throw new ApiException("HTTP " + response.statusCode(), response.statusCode(), response.headers().map(), rawBody, operationId, null);
            } catch (ApiException exception) {
                last = exception;
                if (attempt + 1 >= attempts) { throw exception; }
            } catch (IOException | InterruptedException exception) {
                if (exception instanceof InterruptedException) { Thread.currentThread().interrupt(); }
                last = new NetworkException("Network request failed: " + exception.getMessage());
                if (attempt + 1 >= attempts) { throw last; }
            }
        }
        throw last == null ? new ClientException("Unknown transport failure") : last;
    }

    private static final class RequestParts {
        private final Map<String, Object> query;
        private final Object body;
        private final Map<String, String> headers;
        private RequestParts(Map<String, Object> query, Object body, Map<String, String> headers) { this.query = query; this.body = body; this.headers = headers; }
    }
}
