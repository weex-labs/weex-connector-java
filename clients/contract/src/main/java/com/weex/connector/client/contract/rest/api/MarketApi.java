package com.weex.connector.client.contract.rest.api;

import com.weex.connector.client.common.RestTransport;
import java.util.Map;

public final class MarketApi extends BaseApi {
    MarketApi(RestTransport transport) { super(transport); }

    public com.weex.connector.client.common.ApiResponse getCapiV3MarketDepth(Map<String, Object> request) { return execute("get_capi_v3_market_depth", request); }
    public com.weex.connector.client.common.ApiResponse getCapiV3MarketExchangeInfo(Map<String, Object> request) { return execute("get_capi_v3_market_exchangeInfo", request); }
    public com.weex.connector.client.common.ApiResponse getCapiV3MarketFundingRate(Map<String, Object> request) { return execute("get_capi_v3_market_fundingRate", request); }
    public com.weex.connector.client.common.ApiResponse getCapiV3MarketHistoryKlines(Map<String, Object> request) { return execute("get_capi_v3_market_historyKlines", request); }
    public com.weex.connector.client.common.ApiResponse getCapiV3MarketIndexPriceKlines(Map<String, Object> request) { return execute("get_capi_v3_market_indexPriceKlines", request); }
    public com.weex.connector.client.common.ApiResponse getCapiV3MarketKlines(Map<String, Object> request) { return execute("get_capi_v3_market_klines", request); }
    public com.weex.connector.client.common.ApiResponse getCapiV3MarketMarkPriceKlines(Map<String, Object> request) { return execute("get_capi_v3_market_markPriceKlines", request); }
    public com.weex.connector.client.common.ApiResponse getCapiV3MarketOpenInterest(Map<String, Object> request) { return execute("get_capi_v3_market_openInterest", request); }
    public com.weex.connector.client.common.ApiResponse getCapiV3MarketPremiumIndex(Map<String, Object> request) { return execute("get_capi_v3_market_premiumIndex", request); }
    public com.weex.connector.client.common.ApiResponse getCapiV3MarketSymbolPrice(Map<String, Object> request) { return execute("get_capi_v3_market_symbolPrice", request); }
    public com.weex.connector.client.common.ApiResponse getCapiV3MarketTicker24hr(Map<String, Object> request) { return execute("get_capi_v3_market_ticker_24hr", request); }
    public com.weex.connector.client.common.ApiResponse getCapiV3MarketTickerBookTicker(Map<String, Object> request) { return execute("get_capi_v3_market_ticker_bookTicker", request); }
    public com.weex.connector.client.common.ApiResponse getCapiV3MarketTime(Map<String, Object> request) { return execute("get_capi_v3_market_time", request); }
    public com.weex.connector.client.common.ApiResponse getCapiV3MarketTrades(Map<String, Object> request) { return execute("get_capi_v3_market_trades", request); }
}
