package com.weex.connector.client.contract.rest.api;

import com.weex.connector.client.common.ClientConfiguration;
import com.weex.connector.client.common.RestTransport;
import com.weex.connector.client.common.SignatureConfiguration;
import java.util.Map;

public final class ContractRestApi {
    private final RestTransport transport;
    private final AccountApi accountApi;
    private final MarketApi marketApi;
    private final TradeApi tradeApi;

    public ContractRestApi(ClientConfiguration clientConfiguration, SignatureConfiguration signatureConfiguration) {
        this.transport = new RestTransport(clientConfiguration, signatureConfiguration, Operations.OPERATIONS);
        this.accountApi = new AccountApi(transport);
        this.marketApi = new MarketApi(transport);
        this.tradeApi = new TradeApi(transport);
    }

    public com.weex.connector.client.common.ApiResponse executeOperation(String operationId, Map<String, Object> request) { return transport.execute(operationId, request); }

    public AccountApi getAccountApi() { return accountApi; }
    public MarketApi getMarketApi() { return marketApi; }
    public TradeApi getTradeApi() { return tradeApi; }
}
