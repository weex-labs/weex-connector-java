package com.weex.connector.client.common;

import java.util.LinkedHashMap;
import java.util.Map;

public final class ClientConfiguration {
    private String baseUrl;
    private long timeoutMillis = 30000L;
    private int maxRetries = 0;
    private String userAgent;
    private Map<String, String> baseHeaders = new LinkedHashMap<>();

    public static ClientConfiguration fromEnv(String envPrefix, String baseUrlEnv) {
        ClientConfiguration configuration = new ClientConfiguration();
        configuration.setBaseUrl(System.getenv(baseUrlEnv));
        return configuration;
    }

    public String getBaseUrl() { return baseUrl; }
    public ClientConfiguration setBaseUrl(String baseUrl) { this.baseUrl = baseUrl == null ? null : baseUrl.trim(); return this; }
    public long getTimeoutMillis() { return timeoutMillis; }
    public ClientConfiguration setTimeoutMillis(long timeoutMillis) { this.timeoutMillis = timeoutMillis; return this; }
    public int getMaxRetries() { return maxRetries; }
    public ClientConfiguration setMaxRetries(int maxRetries) { this.maxRetries = maxRetries; return this; }
    public String getUserAgent() { return userAgent; }
    public ClientConfiguration setUserAgent(String userAgent) { this.userAgent = userAgent; return this; }
    public Map<String, String> getBaseHeaders() { return baseHeaders; }
    public ClientConfiguration setBaseHeaders(Map<String, String> baseHeaders) { this.baseHeaders = baseHeaders == null ? new LinkedHashMap<>() : new LinkedHashMap<>(baseHeaders); return this; }
}
