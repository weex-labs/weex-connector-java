package com.weex.connector.client.contract.rest.api;

import com.weex.connector.client.common.ApiResponse;
import com.weex.connector.client.common.RestTransport;
import java.util.Map;

abstract class BaseApi {
    protected final RestTransport transport;
    protected BaseApi(RestTransport transport) { this.transport = transport; }
    protected ApiResponse execute(String operationId, Map<String, Object> request) { return transport.execute(operationId, request); }
}
