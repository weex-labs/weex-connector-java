package com.weex.connector.client.common;

import java.util.Map;

@FunctionalInterface
public interface HeadersSupplier {
    Map<String, String> get() throws Exception;
}
