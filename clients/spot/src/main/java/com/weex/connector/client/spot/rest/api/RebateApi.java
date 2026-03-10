package com.weex.connector.client.spot.rest.api;

import com.weex.connector.client.common.RestTransport;
import java.util.Map;

public final class RebateApi extends BaseApi {
    RebateApi(RestTransport transport) { super(transport); }

    public com.weex.connector.client.common.ApiResponse getAffiliateAssets(Map<String, Object> request) { return execute("getAffiliateAssets", request); }
    public com.weex.connector.client.common.ApiResponse getAffiliateCommission(Map<String, Object> request) { return execute("getAffiliateCommission", request); }
    public com.weex.connector.client.common.ApiResponse getAffiliateDealData(Map<String, Object> request) { return execute("getAffiliateDealData", request); }
    public com.weex.connector.client.common.ApiResponse getAffiliateUIDs(Map<String, Object> request) { return execute("getAffiliateUIDs", request); }
    public com.weex.connector.client.common.ApiResponse getChannelUserTradeAndAsset(Map<String, Object> request) { return execute("getChannelUserTradeAndAsset", request); }
    public com.weex.connector.client.common.ApiResponse getInternalWithdrawalStatus(Map<String, Object> request) { return execute("getInternalWithdrawalStatus", request); }
    public com.weex.connector.client.common.ApiResponse internalWithdrawal(Map<String, Object> request) { return execute("internalWithdrawal", request); }
    public com.weex.connector.client.common.ApiResponse querySubChannelTransactions(Map<String, Object> request) { return execute("querySubChannelTransactions", request); }
    public com.weex.connector.client.common.ApiResponse verifyReferrals(Map<String, Object> request) { return execute("verifyReferrals", request); }
}
