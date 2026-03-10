package com.weex.connector.client.spot.rest.api;

import com.weex.connector.client.common.RestTransport;
import java.util.Map;

public final class AccountApi extends BaseApi {
    AccountApi(RestTransport transport) { super(transport); }

    public com.weex.connector.client.common.ApiResponse getAccountBalance(Map<String, Object> request) { return execute("getAccountBalance", request); }
    public com.weex.connector.client.common.ApiResponse getBillRecords(Map<String, Object> request) { return execute("getBillRecords", request); }
    public com.weex.connector.client.common.ApiResponse getFundingBillRecords(Map<String, Object> request) { return execute("getFundingBillRecords", request); }
    public com.weex.connector.client.common.ApiResponse getTransferRecords(Map<String, Object> request) { return execute("getTransferRecords", request); }
}
