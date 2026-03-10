package com.weex.connector.client.spot.rest.api;

import com.weex.connector.client.common.RestTransport;
import java.util.Map;

public final class MarketApi extends BaseApi {
    MarketApi(RestTransport transport) { super(transport); }

    public com.weex.connector.client.common.ApiResponse getBookTicker(Map<String, Object> request) { return execute("getBookTicker", request); }
    public com.weex.connector.client.common.ApiResponse getDepth(Map<String, Object> request) { return execute("getDepth", request); }
    public com.weex.connector.client.common.ApiResponse getKlines(Map<String, Object> request) { return execute("getKlines", request); }
    public com.weex.connector.client.common.ApiResponse getRecentTrades(Map<String, Object> request) { return execute("getRecentTrades", request); }
    public com.weex.connector.client.common.ApiResponse getTicker24Hr(Map<String, Object> request) { return execute("getTicker24Hr", request); }
    public com.weex.connector.client.common.ApiResponse getTickerPrice(Map<String, Object> request) { return execute("getTickerPrice", request); }
}
