package com.weex.connector.client.common;

import java.lang.reflect.Array;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public final class QueryUtils {
    private QueryUtils() {}
    public static String buildQuery(Map<String, Object> params) {
        if (params == null || params.isEmpty()) { return ""; }
        List<String> keys = new ArrayList<>(params.keySet());
        Collections.sort(keys);
        List<String> pairs = new ArrayList<>();
        for (String key : keys) { appendValue(pairs, key, params.get(key)); }
        return String.join("&", pairs);
    }
    private static void appendValue(List<String> pairs, String key, Object value) {
        if (value == null) { return; }
        if (value instanceof Iterable) { for (Object item : (Iterable<?>) value) { appendValue(pairs, key, item); } return; }
        if (value.getClass().isArray()) { int length = Array.getLength(value); for (int index = 0; index < length; index++) { appendValue(pairs, key, Array.get(value, index)); } return; }
        pairs.add(encode(key) + "=" + encode(normalize(value)));
    }
    private static String normalize(Object value) {
        if (value instanceof Boolean) { return (Boolean) value ? "true" : "false"; }
        if (value instanceof Map || value instanceof Iterable || value.getClass().isArray()) { return JsonUtils.compactJson(value); }
        return String.valueOf(value);
    }
    private static String encode(String value) { return URLEncoder.encode(value, StandardCharsets.UTF_8); }
}
