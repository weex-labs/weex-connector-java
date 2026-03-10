package com.weex.connector.client.common;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ApiException extends RuntimeException {
    private final int statusCode;
    private final Map<String, List<String>> headers;
    private final String responseBody;
    private final String operationId;
    private final Object code;

    public ApiException(String message, int statusCode, Map<String, List<String>> headers, String responseBody, String operationId, Object code) {
        super(message);
        this.statusCode = statusCode;
        this.headers = headers == null ? Collections.emptyMap() : Collections.unmodifiableMap(new LinkedHashMap<>(headers));
        this.responseBody = responseBody == null ? "" : responseBody;
        this.operationId = operationId == null ? "" : operationId;
        this.code = code;
    }

    public int getStatusCode() { return statusCode; }
    public Map<String, List<String>> getHeaders() { return headers; }
    public String getResponseBody() { return responseBody; }
    public String getOperationId() { return operationId; }
    public Object getCode() { return code; }
}
