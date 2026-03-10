package com.weex.connector.client.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.node.TextNode;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

public final class JsonUtils {
    public static final ObjectMapper MAPPER = new ObjectMapper();
    static {
        MAPPER.setSerializationInclusion(JsonInclude.Include.NON_NULL);
        MAPPER.configure(SerializationFeature.ORDER_MAP_ENTRIES_BY_KEYS, true);
    }
    private JsonUtils() {}
    public static String compactJson(Object value) {
        if (value == null) { return ""; }
        try { return MAPPER.writeValueAsString(value); }
        catch (JsonProcessingException exception) { throw new SignatureException("Failed to serialize JSON: " + exception.getMessage()); }
    }
    public static JsonNode parse(String raw) {
        if (raw == null || raw.trim().isEmpty()) { return null; }
        try { return MAPPER.readTree(raw); }
        catch (IOException exception) { return TextNode.valueOf(raw); }
    }
    public static Map<String, Object> readMap(String raw) {
        if (raw == null || raw.trim().isEmpty()) { return new LinkedHashMap<>(); }
        try { return MAPPER.readValue(raw, new TypeReference<Map<String, Object>>() {}); }
        catch (IOException exception) { return new LinkedHashMap<>(); }
    }
    @SuppressWarnings("unchecked")
    public static Map<String, Object> asMap(Object value) {
        if (value instanceof Map) { return new LinkedHashMap<>((Map<String, Object>) value); }
        return new LinkedHashMap<>();
    }
    public static Map<String, String> asStringMap(Object value) {
        Map<String, String> result = new LinkedHashMap<>();
        if (value instanceof Map) { ((Map<?, ?>) value).forEach((key, item) -> result.put(String.valueOf(key), item == null ? "" : String.valueOf(item))); }
        return result;
    }
}
