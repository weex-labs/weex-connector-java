package com.weex.connector.client.common;

import java.util.Collections;
import java.util.List;

public final class Operation {
    private final String method;
    private final String path;
    private final String service;
    private final boolean auth;
    private final List<String> queryFields;
    private final List<String> bodyFields;

    public Operation(String method, String path, String service, boolean auth, List<String> queryFields, List<String> bodyFields) {
        this.method = method;
        this.path = path;
        this.service = service;
        this.auth = auth;
        this.queryFields = queryFields == null ? Collections.emptyList() : queryFields;
        this.bodyFields = bodyFields == null ? Collections.emptyList() : bodyFields;
    }

    public String getMethod() { return method; }
    public String getPath() { return path; }
    public String getService() { return service; }
    public boolean isAuth() { return auth; }
    public List<String> getQueryFields() { return queryFields; }
    public List<String> getBodyFields() { return bodyFields; }
}
