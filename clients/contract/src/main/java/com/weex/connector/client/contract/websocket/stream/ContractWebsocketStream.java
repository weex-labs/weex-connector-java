package com.weex.connector.client.contract.websocket.stream;

import com.weex.connector.client.common.BaseWebSocketClient;
import com.weex.connector.client.common.ClientConfiguration;
import java.util.Map;

public final class ContractWebsocketStream {
    private final BaseWebSocketClient client;

    public ContractWebsocketStream(ClientConfiguration clientConfiguration) {
        this.client = new BaseWebSocketClient(clientConfiguration.getBaseUrl(), clientConfiguration.getTimeoutMillis(), 1500L, () -> Map.of("User-Agent", clientConfiguration.getUserAgent()));
    }

    public void connect() { client.connect(); }
    public void subscribe(String channel) { client.subscribeChannel(channel); }
    public void unsubscribe(String channel) { client.unsubscribeChannel(channel); }
    public Object receive() { return client.receive(); }
    public void close() { client.close(); }

    public void subscribeTicker(String contractId) { subscribe("ticker." + contractId); }
    public void subscribeTrades(String contractId) { subscribe("trades." + contractId); }
    public void subscribeDepth(String contractId, int level) { subscribe("depth." + contractId + "." + level); }
    public void subscribeKline(String contractId, String interval, String priceType) { subscribe("kline." + priceType + "." + contractId + "." + interval); }
}
