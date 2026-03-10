package com.weex.connector.client.contract.rest.api;

import com.weex.connector.client.common.RestTransport;
import java.util.Map;

public final class TradeApi extends BaseApi {
    TradeApi(RestTransport transport) { super(transport); }

    public com.weex.connector.client.common.ApiResponse deleteCapiV3AlgoOpenOrders(Map<String, Object> request) { return execute("delete_capi_v3_algoOpenOrders", request); }
    public com.weex.connector.client.common.ApiResponse deleteCapiV3AlgoOrder(Map<String, Object> request) { return execute("delete_capi_v3_algoOrder", request); }
    public com.weex.connector.client.common.ApiResponse deleteCapiV3AllOpenOrders(Map<String, Object> request) { return execute("delete_capi_v3_allOpenOrders", request); }
    public com.weex.connector.client.common.ApiResponse deleteCapiV3BatchOrders(Map<String, Object> request) { return execute("delete_capi_v3_batchOrders", request); }
    public com.weex.connector.client.common.ApiResponse deleteCapiV3Order(Map<String, Object> request) { return execute("delete_capi_v3_order", request); }
    public com.weex.connector.client.common.ApiResponse getCapiV3AllAlgoOrders(Map<String, Object> request) { return execute("get_capi_v3_allAlgoOrders", request); }
    public com.weex.connector.client.common.ApiResponse getCapiV3OpenAlgoOrders(Map<String, Object> request) { return execute("get_capi_v3_openAlgoOrders", request); }
    public com.weex.connector.client.common.ApiResponse getCapiV3OpenOrders(Map<String, Object> request) { return execute("get_capi_v3_openOrders", request); }
    public com.weex.connector.client.common.ApiResponse getCapiV3Order(Map<String, Object> request) { return execute("get_capi_v3_order", request); }
    public com.weex.connector.client.common.ApiResponse getCapiV3OrderHistory(Map<String, Object> request) { return execute("get_capi_v3_order_history", request); }
    public com.weex.connector.client.common.ApiResponse getCapiV3UserTrades(Map<String, Object> request) { return execute("get_capi_v3_userTrades", request); }
    public com.weex.connector.client.common.ApiResponse postCapiV3AlgoOrder(Map<String, Object> request) { return execute("post_capi_v3_algoOrder", request); }
    public com.weex.connector.client.common.ApiResponse postCapiV3ClosePositions(Map<String, Object> request) { return execute("post_capi_v3_closePositions", request); }
    public com.weex.connector.client.common.ApiResponse postCapiV3ModifyTpSlOrder(Map<String, Object> request) { return execute("post_capi_v3_modifyTpSlOrder", request); }
    public com.weex.connector.client.common.ApiResponse postCapiV3Order(Map<String, Object> request) { return execute("post_capi_v3_order", request); }
    public com.weex.connector.client.common.ApiResponse postCapiV3PlaceTpSlOrder(Map<String, Object> request) { return execute("post_capi_v3_placeTpSlOrder", request); }
}
