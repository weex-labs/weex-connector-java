package com.weex.connector.client.contract.websocket.api;

import com.weex.connector.client.common.BaseWebSocketClient;
import com.weex.connector.client.common.ClientConfiguration;
import com.weex.connector.client.common.SignatureConfiguration;
import com.weex.connector.client.common.SignatureUtils;
import java.util.LinkedHashMap;
import java.util.Map;

public final class ContractWebsocketApi {
    private final ClientConfiguration clientConfiguration;
    private final SignatureConfiguration signatureConfiguration;
    private final BaseWebSocketClient client;

    public ContractWebsocketApi(ClientConfiguration clientConfiguration, SignatureConfiguration signatureConfiguration) {
        this.clientConfiguration = clientConfiguration;
        this.signatureConfiguration = signatureConfiguration;
        this.client = new BaseWebSocketClient(clientConfiguration.getBaseUrl(), clientConfiguration.getTimeoutMillis(), 1500L, this::headers);
    }

    private Map<String, String> headers() {
        Map<String, String> headers = new LinkedHashMap<>();
        headers.put("User-Agent", clientConfiguration.getUserAgent());
        if (signatureConfiguration.getApiKey() != null && !signatureConfiguration.getApiKey().isEmpty() && signatureConfiguration.getSecretKey() != null && !signatureConfiguration.getSecretKey().isEmpty() && signatureConfiguration.getPassphrase() != null && !signatureConfiguration.getPassphrase().isEmpty()) {
            String timestamp = SignatureUtils.makeTimestamp();
            headers.put("ACCESS-KEY", signatureConfiguration.getApiKey());
            headers.put("ACCESS-TIMESTAMP", timestamp);
            headers.put("ACCESS-PASSPHRASE", signatureConfiguration.getPassphrase());
            headers.put("ACCESS-SIGN", SignatureUtils.signWebSocketPrivate(signatureConfiguration.getSecretKey(), timestamp, "/v2/ws/private"));
        }
        return headers;
    }

    public void connect() { client.connect(); }
    public void subscribe(String channel) { client.subscribeChannel(channel); }
    public void unsubscribe(String channel) { client.unsubscribeChannel(channel); }
    public Object receive() { return client.receive(); }
    public void close() { client.close(); }

    public void subscribeAccount() { subscribe("account"); }
    public void subscribePositions() { subscribe("positions"); }
    public void subscribeOrders() { subscribe("orders"); }
    public void subscribeFill() { subscribe("fill"); }
}
