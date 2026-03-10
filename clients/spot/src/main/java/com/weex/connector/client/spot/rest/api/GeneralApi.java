package com.weex.connector.client.spot.rest.api;

import com.weex.connector.client.common.RestTransport;
import java.util.Map;

public final class GeneralApi extends BaseApi {
    GeneralApi(RestTransport transport) { super(transport); }

    public com.weex.connector.client.common.ApiResponse getCoins(Map<String, Object> request) { return execute("getCoins", request); }
    public com.weex.connector.client.common.ApiResponse getExchangeInfo(Map<String, Object> request) { return execute("getExchangeInfo", request); }
    public com.weex.connector.client.common.ApiResponse getServerTime(Map<String, Object> request) { return execute("getServerTime", request); }
    public com.weex.connector.client.common.ApiResponse ping(Map<String, Object> request) { return execute("ping", request); }
}
