package com.weex.connector.client.common;

import com.fasterxml.jackson.databind.JsonNode;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.WebSocket;
import java.time.Duration;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.LinkedBlockingQueue;

public final class BaseWebSocketClient {
    private final String streamUrl;
    private final long reconnectDelayMillis;
    private final HeadersSupplier headersSupplier;
    private final HttpClient client;
    private final Set<String> subscriptions = new TreeSet<>();
    private final BlockingQueue<Object> messages = new LinkedBlockingQueue<>();
    private volatile WebSocket socket;

    public BaseWebSocketClient(String streamUrl, long timeoutMillis, long reconnectDelayMillis, HeadersSupplier headersSupplier) {
        this.streamUrl = streamUrl;
        this.reconnectDelayMillis = reconnectDelayMillis;
        this.headersSupplier = headersSupplier;
        this.client = HttpClient.newBuilder().connectTimeout(Duration.ofMillis(timeoutMillis)).build();
    }

    public synchronized void connect() {
        if (socket != null) { return; }
        if (streamUrl == null || streamUrl.trim().isEmpty()) { throw new ClientException("WebSocket stream URL is not configured"); }
        WebSocket.Builder builder = client.newWebSocketBuilder().connectTimeout(Duration.ofSeconds(30));
        try { headersSupplier.get().forEach(builder::header); }
        catch (Exception exception) { throw new ClientException("Failed to build websocket headers: " + exception.getMessage()); }
        socket = builder.buildAsync(URI.create(streamUrl), new WebSocket.Listener() {
            @Override
            public void onOpen(WebSocket webSocket) { socket = webSocket; webSocket.request(1); }
            @Override
            public CompletionStage<?> onText(WebSocket webSocket, CharSequence data, boolean last) {
                String text = data.toString();
                JsonNode parsed = JsonUtils.parse(text);
                if (parsed != null && parsed.isObject() && "ping".equals(parsed.path("event").asText()) && parsed.has("time")) {
                    sendJson(Map.of("event", "pong", "time", JsonUtils.MAPPER.convertValue(parsed.get("time"), Object.class)));
                }
                messages.offer(parsed != null ? parsed : text);
                webSocket.request(1);
                return CompletableFuture.completedFuture(null);
            }
            @Override
            public CompletionStage<?> onClose(WebSocket webSocket, int statusCode, String reason) { socket = null; return CompletableFuture.completedFuture(null); }
            @Override
            public void onError(WebSocket webSocket, Throwable error) { socket = null; }
        }).join();
    }

    public synchronized void reconnect() {
        close();
        try { Thread.sleep(reconnectDelayMillis); } catch (InterruptedException interruptedException) { Thread.currentThread().interrupt(); }
        connect();
        subscriptions.forEach(channel -> sendJson(Map.of("event", "subscribe", "channel", channel)));
    }

    public void sendJson(Map<String, Object> payload) {
        connect();
        String text = JsonUtils.compactJson(payload);
        if (socket == null || !socket.sendText(text, true).isDone()) { reconnect(); }
    }

    public Object receive() {
        connect();
        try { return messages.take(); }
        catch (InterruptedException interruptedException) { Thread.currentThread().interrupt(); throw new ClientException("Interrupted while waiting for websocket message"); }
    }

    public void subscribeChannel(String channel) { sendJson(Map.of("event", "subscribe", "channel", channel)); subscriptions.add(channel); }
    public void unsubscribeChannel(String channel) { sendJson(Map.of("event", "unsubscribe", "channel", channel)); subscriptions.remove(channel); }
    public synchronized void close() { if (socket != null) { socket.sendClose(WebSocket.NORMAL_CLOSURE, "bye"); socket = null; } }
}
