package com.weex.connector.client.spot.rest.api;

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
        data.put("cancelBatchOrders", new Operation("DELETE", "/api/v3/order/batch", "Trade", true, Collections.emptyList(), Arrays.asList("symbol", "orderIds", "origClientOrderIds")));
        data.put("cancelOpenOrders", new Operation("DELETE", "/api/v3/openOrders", "Trade", true, Arrays.asList("symbol"), Collections.emptyList()));
        data.put("cancelOrder", new Operation("DELETE", "/api/v3/order", "Trade", true, Arrays.asList("symbol", "orderId", "origClientOrderId"), Collections.emptyList()));
        data.put("getAccountBalance", new Operation("GET", "/api/v3/account/", "Account", true, Collections.emptyList(), Collections.emptyList()));
        data.put("getAffiliateAssets", new Operation("GET", "/api/v3/agency/getAssert", "Rebate", true, Arrays.asList("userId", "startTime", "endTime"), Collections.emptyList()));
        data.put("getAffiliateCommission", new Operation("GET", "/api/v3/rebate/affiliate/getAffiliateCommission", "Rebate", true, Arrays.asList("uid", "startTime", "endTime", "coin", "productType", "page", "pageSize"), Collections.emptyList()));
        data.put("getAffiliateDealData", new Operation("GET", "/api/v3/agency/getDealData", "Rebate", true, Arrays.asList("userIds", "startTime", "endTime"), Collections.emptyList()));
        data.put("getAffiliateUIDs", new Operation("GET", "/api/v3/rebate/affiliate/getAffiliateUIDs", "Rebate", true, Arrays.asList("uid", "startTime", "endTime", "page", "pageSize"), Collections.emptyList()));
        data.put("getAllOrders", new Operation("GET", "/api/v3/allOrders", "Trade", true, Arrays.asList("symbol", "startTime", "endTime", "limit", "page"), Collections.emptyList()));
        data.put("getBillRecords", new Operation("POST", "/api/v3/account/bills", "Account", true, Collections.emptyList(), Arrays.asList("coinId", "bizType", "after", "before", "limit")));
        data.put("getBookTicker", new Operation("GET", "/api/v3/market/ticker/bookTicker", "Market", false, Arrays.asList("symbol", "symbols"), Collections.emptyList()));
        data.put("getChannelUserTradeAndAsset", new Operation("GET", "/api/v3/rebate/affiliate/getChannelUserTradeAndAsset", "Rebate", true, Arrays.asList("uid", "startTime", "endTime", "page", "pageSize"), Collections.emptyList()));
        data.put("getCoins", new Operation("GET", "/api/v3/coins", "General", false, Collections.emptyList(), Collections.emptyList()));
        data.put("getDepth", new Operation("GET", "/api/v3/market/depth", "Market", false, Arrays.asList("symbol", "limit"), Collections.emptyList()));
        data.put("getExchangeInfo", new Operation("GET", "/api/v3/exchangeInfo", "General", false, Arrays.asList("symbol", "symbols", "symbolStatus"), Collections.emptyList()));
        data.put("getFundingBillRecords", new Operation("POST", "/api/v3/account/fundingBills", "Account", true, Collections.emptyList(), Arrays.asList("coinId", "bizType", "startTime", "endTime", "pageIndex", "pageSize")));
        data.put("getInternalWithdrawalStatus", new Operation("GET", "/api/v3/rebate/affiliate/getInternalWithdrawalStatus", "Rebate", true, Arrays.asList("withdrawID", "coin", "startTime", "endTime", "fromAccountType", "toAccountType", "page", "pageSize"), Collections.emptyList()));
        data.put("getKlines", new Operation("GET", "/api/v3/market/klines", "Market", false, Arrays.asList("symbol", "interval"), Collections.emptyList()));
        data.put("getMyTrades", new Operation("GET", "/api/v3/myTrades", "Trade", true, Arrays.asList("symbol", "orderId", "startTime", "endTime", "limit"), Collections.emptyList()));
        data.put("getOpenOrders", new Operation("GET", "/api/v3/openOrders", "Trade", true, Arrays.asList("symbol"), Collections.emptyList()));
        data.put("getOrder", new Operation("GET", "/api/v3/order", "Trade", true, Arrays.asList("orderId", "origClientOrderId"), Collections.emptyList()));
        data.put("getRecentTrades", new Operation("GET", "/api/v3/market/trades", "Market", false, Arrays.asList("symbol", "limit"), Collections.emptyList()));
        data.put("getServerTime", new Operation("GET", "/api/v3/time", "General", false, Collections.emptyList(), Collections.emptyList()));
        data.put("getTicker24Hr", new Operation("GET", "/api/v3/market/ticker/24hr", "Market", false, Arrays.asList("symbol", "symbols"), Collections.emptyList()));
        data.put("getTickerPrice", new Operation("GET", "/api/v3/market/ticker/price", "Market", false, Arrays.asList("symbol", "symbols"), Collections.emptyList()));
        data.put("getTransferRecords", new Operation("GET", "/api/v3/account/transferRecords", "Account", true, Arrays.asList("coinId", "fromType", "limit", "after", "before"), Collections.emptyList()));
        data.put("internalWithdrawal", new Operation("POST", "/api/v3/rebate/affiliate/internalWithdrawal", "Rebate", true, Collections.emptyList(), Arrays.asList("toUserId", "coin", "amount", "fromAccountType", "toAccountType")));
        data.put("ping", new Operation("GET", "/api/v3/ping", "General", false, Collections.emptyList(), Collections.emptyList()));
        data.put("placeOrder", new Operation("POST", "/api/v3/order", "Trade", true, Collections.emptyList(), Arrays.asList("symbol", "side", "type", "timeInForce", "quantity", "price", "newClientOrderId")));
        data.put("querySubChannelTransactions", new Operation("POST", "/api/v3/rebate/affiliate/querySubChannelTransactions", "Rebate", true, Collections.emptyList(), Arrays.asList("subUid", "startTime", "endTime", "productType", "pageNum", "pageSize")));
        data.put("verifyReferrals", new Operation("GET", "/api/v3/agency/verifyReferrals", "Rebate", true, Arrays.asList("userIds"), Collections.emptyList()));
        return Collections.unmodifiableMap(data);
    }
}
