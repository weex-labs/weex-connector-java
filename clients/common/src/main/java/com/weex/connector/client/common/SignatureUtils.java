package com.weex.connector.client.common;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Base64;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public final class SignatureUtils {
    private SignatureUtils() {}
    public static String makeTimestamp() { return String.valueOf(Instant.now().toEpochMilli()); }
    public static String signMessage(String secret, String message) {
        if (secret == null || secret.trim().isEmpty()) { throw new SignatureException("Missing API secret for signing"); }
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
            byte[] digest = mac.doFinal(message.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(digest);
        } catch (Exception exception) {
            throw new SignatureException("Failed to sign request: " + exception.getMessage());
        }
    }
    public static String signRest(String secret, String timestamp, String method, String requestPath, String queryString, String bodyText) {
        String suffix = queryString == null || queryString.isEmpty() ? "" : "?" + queryString;
        return signMessage(secret, timestamp + method.toUpperCase() + requestPath + suffix + (bodyText == null ? "" : bodyText));
    }
    public static String signWebSocketPrivate(String secret, String timestamp, String requestPath) {
        String path = requestPath == null || requestPath.isEmpty() ? "/v2/ws/private" : requestPath;
        return signMessage(secret, timestamp + path);
    }
}
