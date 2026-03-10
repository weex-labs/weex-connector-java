package com.weex.connector.client.contract;

import com.weex.connector.client.common.ClientConfiguration;
import com.weex.connector.client.common.SignatureConfiguration;
import com.weex.connector.client.contract.rest.api.ContractRestApi;
import com.weex.connector.client.contract.websocket.api.ContractWebsocketApi;
import com.weex.connector.client.contract.websocket.stream.ContractWebsocketStream;

public final class WeexContractClient {
    public static final String VERSION = "0.1.0-SNAPSHOT";
    public static final String REST_API_PROD_URL = "https://api-contract.weex.com";
    public static final String WS_API_PROD_URL = "wss://ws-contract.weex.com/v2/ws/private";
    public static final String WS_STREAMS_PROD_URL = "wss://ws-contract.weex.com/v2/ws/public";

    private final ContractRestApi restApi;
    private final ContractWebsocketApi websocketApi;
    private final ContractWebsocketStream websocketStreams;

    private WeexContractClient(ContractRestApi restApi, ContractWebsocketApi websocketApi, ContractWebsocketStream websocketStreams) { this.restApi = restApi; this.websocketApi = websocketApi; this.websocketStreams = websocketStreams; }

    public static WeexContractClient fromEnv() { return fromEnv("WEEX_"); }
    public static WeexContractClient fromEnv(String envPrefix) {
        ClientConfiguration restConfig = ClientConfiguration.fromEnv(envPrefix, "WEEX_BASE_URL").setUserAgent(defaultUserAgent()).setBaseUrl(defaultIfBlank(System.getenv("WEEX_BASE_URL"), REST_API_PROD_URL));
        SignatureConfiguration restSignature = SignatureConfiguration.fromEnv(envPrefix);
        ClientConfiguration wsApiConfig = ClientConfiguration.fromEnv(envPrefix, "WEEX_WS_PRIVATE_URL").setUserAgent(defaultUserAgent()).setBaseUrl(defaultIfBlank(System.getenv("WEEX_WS_PRIVATE_URL"), WS_API_PROD_URL));
        SignatureConfiguration wsApiSignature = SignatureConfiguration.fromEnv(envPrefix);
        ClientConfiguration wsStreamConfig = ClientConfiguration.fromEnv("", "WEEX_WS_PUBLIC_URL").setUserAgent(defaultUserAgent()).setBaseUrl(defaultIfBlank(System.getenv("WEEX_WS_PUBLIC_URL"), WS_STREAMS_PROD_URL));
        return new WeexContractClient(new ContractRestApi(restConfig, restSignature), new ContractWebsocketApi(wsApiConfig, wsApiSignature), new ContractWebsocketStream(wsStreamConfig));
    }

    public ContractRestApi getRestApi() { return restApi; }
    public ContractWebsocketApi getWebsocketApi() { return websocketApi; }
    public ContractWebsocketStream getWebsocketStreams() { return websocketStreams; }
    private static String defaultUserAgent() { return "weex-contract-sdk/" + VERSION + " (Java/" + System.getProperty("java.version") + "; " + System.getProperty("os.name") + ")"; }
    private static String defaultIfBlank(String value, String fallback) { return value == null || value.trim().isEmpty() ? fallback : value.trim(); }
}
