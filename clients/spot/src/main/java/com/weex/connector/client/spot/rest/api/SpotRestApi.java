package com.weex.connector.client.spot.rest.api;

import com.weex.connector.client.common.ClientConfiguration;
import com.weex.connector.client.common.RestTransport;
import com.weex.connector.client.common.SignatureConfiguration;
import java.util.Map;

public final class SpotRestApi {
    private final RestTransport transport;
    private final GeneralApi generalApi;
    private final MarketApi marketApi;
    private final TradeApi tradeApi;
    private final AccountApi accountApi;
    private final RebateApi rebateApi;

    public SpotRestApi(ClientConfiguration clientConfiguration, SignatureConfiguration signatureConfiguration) {
        this.transport = new RestTransport(clientConfiguration, signatureConfiguration, Operations.OPERATIONS);
        this.generalApi = new GeneralApi(transport);
        this.marketApi = new MarketApi(transport);
        this.tradeApi = new TradeApi(transport);
        this.accountApi = new AccountApi(transport);
        this.rebateApi = new RebateApi(transport);
    }

    public com.weex.connector.client.common.ApiResponse executeOperation(String operationId, Map<String, Object> request) { return transport.execute(operationId, request); }

    public GeneralApi getGeneralApi() { return generalApi; }
    public MarketApi getMarketApi() { return marketApi; }
    public TradeApi getTradeApi() { return tradeApi; }
    public AccountApi getAccountApi() { return accountApi; }
    public RebateApi getRebateApi() { return rebateApi; }
}
