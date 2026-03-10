package com.weex.connector.client.contract.tools;

import com.weex.connector.client.common.ApiException;
import com.weex.connector.client.common.ApiResponse;
import com.weex.connector.client.common.JsonUtils;
import com.weex.connector.client.contract.WeexContractClient;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class LiveCli {
    private LiveCli() {}

    public static void main(String[] args) {
        Map<String, String> arguments = parseArgs(args);
        String operationId = arguments.getOrDefault("operation", "");
        String requestJson = arguments.getOrDefault("request-json", "");
        String authProfile = arguments.getOrDefault("auth-profile", "default");
        boolean showSensitiveOutput = includeSensitiveOutput(arguments);
        Map<String, Object> request = JsonUtils.readMap(requestJson);
        WeexContractClient client =
                "partner".equals(authProfile)
                        ? WeexContractClient.fromEnv("WEEX_PARTNER_")
                        : WeexContractClient.fromEnv("WEEX_");
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("status", null);
        result.put("raw_body", "");
        result.put("response_headers", emptyHeaders());
        result.put("transport_error", "");
        try {
            ApiResponse response = client.getRestApi().executeOperation(operationId, request);
            result.put("status", response.getStatusCode());
            if (showSensitiveOutput) {
                result.put("raw_body", response.getRawBody());
                result.put("response_headers", response.getHeaders() == null ? emptyHeaders() : response.getHeaders());
            }
        } catch (ApiException exception) {
            result.put("status", exception.getStatusCode() == 0 ? null : exception.getStatusCode());
            if (showSensitiveOutput) {
                result.put("raw_body", exception.getResponseBody());
                result.put("response_headers", exception.getHeaders() == null ? emptyHeaders() : exception.getHeaders());
            }
            result.put("transport_error", exception.getClass().getSimpleName() + ": " + exception.getMessage());
        } catch (Exception exception) {
            result.put("transport_error", exception.getClass().getSimpleName() + ": " + exception.getMessage());
        }
        System.out.println(JsonUtils.compactJson(result));
    }

    private static Map<String, String> parseArgs(String[] args) {
        Map<String, String> parsed = new LinkedHashMap<>();
        for (int i = 0; i < args.length; i++) {
            if (!args[i].startsWith("--")) {
                continue;
            }
            String value = i + 1 < args.length ? args[++i] : "";
            parsed.put(args[i - 1].substring(2), value);
        }
        return parsed;
    }

    private static boolean includeSensitiveOutput(Map<String, String> arguments) {
        String cliValue = arguments.get("include-sensitive-output");
        if (cliValue != null) {
            return isTruthy(cliValue);
        }
        return isTruthy(System.getenv("WEEX_LIVE_CLI_INCLUDE_SENSITIVE"));
    }

    private static boolean isTruthy(String value) {
        if (value == null) {
            return false;
        }
        String normalized = value.trim();
        return "1".equals(normalized)
                || "true".equalsIgnoreCase(normalized)
                || "yes".equalsIgnoreCase(normalized)
                || "on".equalsIgnoreCase(normalized);
    }

    private static Map<String, List<String>> emptyHeaders() {
        return new LinkedHashMap<>();
    }
}
