package com.weex.connector.client.common;

import com.fasterxml.jackson.databind.JsonNode;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ApiResponse {
    private final int statusCode;
    private final Map<String, List<String>> headers;
    private final JsonNode data;
    private final String rawBody;
    private final long elapsedMs;
    private final String operationId;

    public ApiResponse(int statusCode, Map<String, List<String>> headers, JsonNode data, String rawBody, long elapsedMs, String operationId) {
        this.statusCode = statusCode;
        this.headers = headers == null ? Collections.emptyMap() : Collections.unmodifiableMap(new LinkedHashMap<>(headers));
        this.data = data;
        this.rawBody = rawBody == null ? "" : rawBody;
        this.elapsedMs = elapsedMs;
        this.operationId = operationId == null ? "" : operationId;
    }

    public int getStatusCode() { return statusCode; }
    public Map<String, List<String>> getHeaders() { return headers; }
    public JsonNode getData() { return data; }
    public String getRawBody() { return rawBody; }
    public long getElapsedMs() { return elapsedMs; }
    public String getOperationId() { return operationId; }
}
