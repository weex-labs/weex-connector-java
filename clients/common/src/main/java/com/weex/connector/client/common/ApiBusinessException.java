package com.weex.connector.client.common;

import java.util.List;
import java.util.Map;

public final class ApiBusinessException extends ApiException {
    public ApiBusinessException(String message, int statusCode, Map<String, List<String>> headers, String responseBody, String operationId, Object code) {
        super(message, statusCode, headers, responseBody, operationId, code);
    }
}
