package com.weex.connector.client.contract.rest.api;

import com.weex.connector.client.common.Operation;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public final class Operations {
    public static final Map<String, Operation> OPERATIONS = create();
    private Operations() {}
    private static Map<String, Operation> create() {
        Map<String, Operation> data = new LinkedHashMap<>();
        data.put("delete_capi_v3_algoOpenOrders", new Operation("DELETE", "/capi/v3/algoOpenOrders", "Trade", true, Arrays.asList("symbol"), Collections.emptyList()));
        data.put("delete_capi_v3_algoOrder", new Operation("DELETE", "/capi/v3/algoOrder", "Trade", true, Arrays.asList("orderId"), Collections.emptyList()));
        data.put("delete_capi_v3_allOpenOrders", new Operation("DELETE", "/capi/v3/allOpenOrders", "Trade", true, Arrays.asList("symbol"), Collections.emptyList()));
        data.put("delete_capi_v3_batchOrders", new Operation("DELETE", "/capi/v3/batchOrders", "Trade", true, Collections.emptyList(), Arrays.asList("orderIdList", "origClientOrderIdList")));
        data.put("delete_capi_v3_order", new Operation("DELETE", "/capi/v3/order", "Trade", true, Arrays.asList("orderId", "origClientOrderId"), Collections.emptyList()));
        data.put("get_capi_v3_account_accountConfig", new Operation("GET", "/capi/v3/account/accountConfig", "Account", true, Collections.emptyList(), Collections.emptyList()));
        data.put("get_capi_v3_account_balance", new Operation("GET", "/capi/v3/account/balance", "Account", true, Collections.emptyList(), Collections.emptyList()));
        data.put("get_capi_v3_account_commissionRate", new Operation("GET", "/capi/v3/account/commissionRate", "Account", true, Arrays.asList("symbol"), Collections.emptyList()));
        data.put("get_capi_v3_account_position_allPosition", new Operation("GET", "/capi/v3/account/position/allPosition", "Account", true, Collections.emptyList(), Collections.emptyList()));
        data.put("get_capi_v3_account_position_singlePosition", new Operation("GET", "/capi/v3/account/position/singlePosition", "Account", true, Arrays.asList("symbol"), Collections.emptyList()));
        data.put("get_capi_v3_account_symbolConfig", new Operation("GET", "/capi/v3/account/symbolConfig", "Account", true, Arrays.asList("symbol"), Collections.emptyList()));
        data.put("get_capi_v3_allAlgoOrders", new Operation("GET", "/capi/v3/allAlgoOrders", "Trade", true, Arrays.asList("symbol", "startTime", "endTime", "limit"), Collections.emptyList()));
        data.put("get_capi_v3_market_depth", new Operation("GET", "/capi/v3/market/depth", "Market", false, Arrays.asList("symbol", "limit"), Collections.emptyList()));
        data.put("get_capi_v3_market_exchangeInfo", new Operation("GET", "/capi/v3/market/exchangeInfo", "Market", false, Arrays.asList("symbol"), Collections.emptyList()));
        data.put("get_capi_v3_market_fundingRate", new Operation("GET", "/capi/v3/market/fundingRate", "Market", false, Arrays.asList("symbol", "startTime", "endTime", "limit"), Collections.emptyList()));
        data.put("get_capi_v3_market_historyKlines", new Operation("GET", "/capi/v3/market/historyKlines", "Market", false, Arrays.asList("symbol", "interval", "startTime", "endTime", "limit", "priceType"), Collections.emptyList()));
        data.put("get_capi_v3_market_indexPriceKlines", new Operation("GET", "/capi/v3/market/indexPriceKlines", "Market", false, Arrays.asList("symbol", "interval", "limit"), Collections.emptyList()));
        data.put("get_capi_v3_market_klines", new Operation("GET", "/capi/v3/market/klines", "Market", false, Arrays.asList("symbol", "interval", "limit"), Collections.emptyList()));
        data.put("get_capi_v3_market_markPriceKlines", new Operation("GET", "/capi/v3/market/markPriceKlines", "Market", false, Arrays.asList("symbol", "interval", "limit"), Collections.emptyList()));
        data.put("get_capi_v3_market_openInterest", new Operation("GET", "/capi/v3/market/openInterest", "Market", false, Arrays.asList("symbol"), Collections.emptyList()));
        data.put("get_capi_v3_market_premiumIndex", new Operation("GET", "/capi/v3/market/premiumIndex", "Market", false, Arrays.asList("symbol"), Collections.emptyList()));
        data.put("get_capi_v3_market_symbolPrice", new Operation("GET", "/capi/v3/market/symbolPrice", "Market", false, Arrays.asList("symbol", "priceType"), Collections.emptyList()));
        data.put("get_capi_v3_market_ticker_24hr", new Operation("GET", "/capi/v3/market/ticker/24hr", "Market", false, Arrays.asList("symbol"), Collections.emptyList()));
        data.put("get_capi_v3_market_ticker_bookTicker", new Operation("GET", "/capi/v3/market/ticker/bookTicker", "Market", false, Arrays.asList("symbol"), Collections.emptyList()));
        data.put("get_capi_v3_market_time", new Operation("GET", "/capi/v3/market/time", "Market", false, Collections.emptyList(), Collections.emptyList()));
        data.put("get_capi_v3_market_trades", new Operation("GET", "/capi/v3/market/trades", "Market", false, Arrays.asList("symbol", "limit"), Collections.emptyList()));
        data.put("get_capi_v3_openAlgoOrders", new Operation("GET", "/capi/v3/openAlgoOrders", "Trade", true, Arrays.asList("symbol", "startTime", "endTime", "page", "limit"), Collections.emptyList()));
        data.put("get_capi_v3_openOrders", new Operation("GET", "/capi/v3/openOrders", "Trade", true, Arrays.asList("symbol", "orderId", "startTime", "endTime", "limit", "page"), Collections.emptyList()));
        data.put("get_capi_v3_order", new Operation("GET", "/capi/v3/order", "Trade", true, Arrays.asList("orderId"), Collections.emptyList()));
        data.put("get_capi_v3_order_history", new Operation("GET", "/capi/v3/order/history", "Trade", true, Arrays.asList("symbol", "limit", "startTime", "endTime", "page"), Collections.emptyList()));
        data.put("get_capi_v3_userTrades", new Operation("GET", "/capi/v3/userTrades", "Trade", true, Arrays.asList("symbol", "orderId", "startTime", "endTime", "limit"), Collections.emptyList()));
        data.put("post_capi_v3_account_income", new Operation("POST", "/capi/v3/account/income", "Account", true, Collections.emptyList(), Arrays.asList("asset", "symbol", "incomeType", "startTime", "endTime", "limit")));
        data.put("post_capi_v3_account_leverage", new Operation("POST", "/capi/v3/account/leverage", "Account", true, Collections.emptyList(), Arrays.asList("symbol", "marginType", "crossLeverage", "isolatedLongLeverage", "isolatedShortLeverage")));
        data.put("post_capi_v3_account_marginType", new Operation("POST", "/capi/v3/account/marginType", "Account", true, Collections.emptyList(), Arrays.asList("symbol", "marginType", "separatedType")));
        data.put("post_capi_v3_account_modifyAutoAppendMargin", new Operation("POST", "/capi/v3/account/modifyAutoAppendMargin", "Account", true, Collections.emptyList(), Arrays.asList("positionId", "autoAppendMargin")));
        data.put("post_capi_v3_account_positionMargin", new Operation("POST", "/capi/v3/account/positionMargin", "Account", true, Collections.emptyList(), Arrays.asList("isolatedPositionId", "amount", "type")));
        data.put("post_capi_v3_algoOrder", new Operation("POST", "/capi/v3/algoOrder", "Trade", true, Collections.emptyList(), Arrays.asList("symbol", "side", "positionSide", "type", "quantity", "price", "triggerPrice", "clientAlgoId", "presetTakeProfitPrice", "presetStopLossPrice", "TpWorkingType", "SlWorkingType")));
        data.put("post_capi_v3_closePositions", new Operation("POST", "/capi/v3/closePositions", "Trade", true, Collections.emptyList(), Arrays.asList("symbol")));
        data.put("post_capi_v3_modifyTpSlOrder", new Operation("POST", "/capi/v3/modifyTpSlOrder", "Trade", true, Collections.emptyList(), Arrays.asList("orderId", "triggerPrice", "executePrice", "triggerPriceType")));
        data.put("post_capi_v3_order", new Operation("POST", "/capi/v3/order", "Trade", true, Collections.emptyList(), Arrays.asList("symbol", "side", "positionSide", "type", "timeInForce", "quantity", "price", "newClientOrderId", "tpTriggerPrice", "slTriggerPrice", "TpWorkingType", "SlWorkingType")));
        data.put("post_capi_v3_placeTpSlOrder", new Operation("POST", "/capi/v3/placeTpSlOrder", "Trade", true, Collections.emptyList(), Arrays.asList("symbol", "clientAlgoId", "planType", "triggerPrice", "executePrice", "quantity", "positionSide", "triggerPriceType")));
        return Collections.unmodifiableMap(data);
    }
}
