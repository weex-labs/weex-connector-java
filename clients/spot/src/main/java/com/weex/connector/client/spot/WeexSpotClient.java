package com.weex.connector.client.spot;

import com.weex.connector.client.common.ClientConfiguration;
import com.weex.connector.client.common.SignatureConfiguration;
import com.weex.connector.client.spot.rest.api.SpotRestApi;
import com.weex.connector.client.spot.websocket.api.SpotWebsocketApi;
import com.weex.connector.client.spot.websocket.stream.SpotWebsocketStream;

public final class WeexSpotClient {
    public static final String VERSION = "0.1.0-SNAPSHOT";
    public static final String REST_API_PROD_URL = "https://api-spot.weex.com";
    public static final String WS_API_PROD_URL = "wss://ws-spot.weex.com/v2/ws/private";
    public static final String WS_STREAMS_PROD_URL = "wss://ws-spot.weex.com/v2/ws/public";

    private final SpotRestApi restApi;
    private final SpotWebsocketApi websocketApi;
    private final SpotWebsocketStream websocketStreams;

    private WeexSpotClient(SpotRestApi restApi, SpotWebsocketApi websocketApi, SpotWebsocketStream websocketStreams) { this.restApi = restApi; this.websocketApi = websocketApi; this.websocketStreams = websocketStreams; }

    public static WeexSpotClient fromEnv() { return fromEnv("WEEX_"); }
    public static WeexSpotClient fromEnv(String envPrefix) {
        ClientConfiguration restConfig = ClientConfiguration.fromEnv(envPrefix, "WEEX_BASE_URL").setUserAgent(defaultUserAgent()).setBaseUrl(defaultIfBlank(System.getenv("WEEX_BASE_URL"), REST_API_PROD_URL));
        SignatureConfiguration restSignature = SignatureConfiguration.fromEnv(envPrefix);
        ClientConfiguration wsApiConfig = ClientConfiguration.fromEnv(envPrefix, "WEEX_WS_PRIVATE_URL").setUserAgent(defaultUserAgent()).setBaseUrl(defaultIfBlank(System.getenv("WEEX_WS_PRIVATE_URL"), WS_API_PROD_URL));
        SignatureConfiguration wsApiSignature = SignatureConfiguration.fromEnv(envPrefix);
        ClientConfiguration wsStreamConfig = ClientConfiguration.fromEnv("", "WEEX_WS_PUBLIC_URL").setUserAgent(defaultUserAgent()).setBaseUrl(defaultIfBlank(System.getenv("WEEX_WS_PUBLIC_URL"), WS_STREAMS_PROD_URL));
        return new WeexSpotClient(new SpotRestApi(restConfig, restSignature), new SpotWebsocketApi(wsApiConfig, wsApiSignature), new SpotWebsocketStream(wsStreamConfig));
    }

    public SpotRestApi getRestApi() { return restApi; }
    public SpotWebsocketApi getWebsocketApi() { return websocketApi; }
    public SpotWebsocketStream getWebsocketStreams() { return websocketStreams; }
    private static String defaultUserAgent() { return "weex-spot-sdk/" + VERSION + " (Java/" + System.getProperty("java.version") + "; " + System.getProperty("os.name") + ")"; }
    private static String defaultIfBlank(String value, String fallback) { return value == null || value.trim().isEmpty() ? fallback : value.trim(); }
}
