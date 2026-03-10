package com.weex.connector.client.spot.rest.api;

import com.weex.connector.client.common.RestTransport;
import java.util.Map;

public final class TradeApi extends BaseApi {
    TradeApi(RestTransport transport) { super(transport); }

    public com.weex.connector.client.common.ApiResponse cancelBatchOrders(Map<String, Object> request) { return execute("cancelBatchOrders", request); }
    public com.weex.connector.client.common.ApiResponse cancelOpenOrders(Map<String, Object> request) { return execute("cancelOpenOrders", request); }
    public com.weex.connector.client.common.ApiResponse cancelOrder(Map<String, Object> request) { return execute("cancelOrder", request); }
    public com.weex.connector.client.common.ApiResponse getAllOrders(Map<String, Object> request) { return execute("getAllOrders", request); }
    public com.weex.connector.client.common.ApiResponse getMyTrades(Map<String, Object> request) { return execute("getMyTrades", request); }
    public com.weex.connector.client.common.ApiResponse getOpenOrders(Map<String, Object> request) { return execute("getOpenOrders", request); }
    public com.weex.connector.client.common.ApiResponse getOrder(Map<String, Object> request) { return execute("getOrder", request); }
    public com.weex.connector.client.common.ApiResponse placeOrder(Map<String, Object> request) { return execute("placeOrder", request); }
}
