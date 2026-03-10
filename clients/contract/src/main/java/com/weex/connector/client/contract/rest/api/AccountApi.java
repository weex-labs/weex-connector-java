package com.weex.connector.client.contract.rest.api;

import com.weex.connector.client.common.RestTransport;
import java.util.Map;

public final class AccountApi extends BaseApi {
    AccountApi(RestTransport transport) { super(transport); }

    public com.weex.connector.client.common.ApiResponse getCapiV3AccountAccountConfig(Map<String, Object> request) { return execute("get_capi_v3_account_accountConfig", request); }
    public com.weex.connector.client.common.ApiResponse getCapiV3AccountBalance(Map<String, Object> request) { return execute("get_capi_v3_account_balance", request); }
    public com.weex.connector.client.common.ApiResponse getCapiV3AccountCommissionRate(Map<String, Object> request) { return execute("get_capi_v3_account_commissionRate", request); }
    public com.weex.connector.client.common.ApiResponse getCapiV3AccountPositionAllPosition(Map<String, Object> request) { return execute("get_capi_v3_account_position_allPosition", request); }
    public com.weex.connector.client.common.ApiResponse getCapiV3AccountPositionSinglePosition(Map<String, Object> request) { return execute("get_capi_v3_account_position_singlePosition", request); }
    public com.weex.connector.client.common.ApiResponse getCapiV3AccountSymbolConfig(Map<String, Object> request) { return execute("get_capi_v3_account_symbolConfig", request); }
    public com.weex.connector.client.common.ApiResponse postCapiV3AccountIncome(Map<String, Object> request) { return execute("post_capi_v3_account_income", request); }
    public com.weex.connector.client.common.ApiResponse postCapiV3AccountLeverage(Map<String, Object> request) { return execute("post_capi_v3_account_leverage", request); }
    public com.weex.connector.client.common.ApiResponse postCapiV3AccountMarginType(Map<String, Object> request) { return execute("post_capi_v3_account_marginType", request); }
    public com.weex.connector.client.common.ApiResponse postCapiV3AccountModifyAutoAppendMargin(Map<String, Object> request) { return execute("post_capi_v3_account_modifyAutoAppendMargin", request); }
    public com.weex.connector.client.common.ApiResponse postCapiV3AccountPositionMargin(Map<String, Object> request) { return execute("post_capi_v3_account_positionMargin", request); }
}
