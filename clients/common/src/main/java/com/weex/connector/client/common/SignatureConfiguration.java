package com.weex.connector.client.common;

public final class SignatureConfiguration {
    private String apiKey;
    private String secretKey;
    private String passphrase;

    public static SignatureConfiguration fromEnv(String envPrefix) {
        String prefix = envPrefix == null || envPrefix.trim().isEmpty() ? "WEEX_" : (envPrefix.endsWith("_") ? envPrefix : envPrefix + "_");
        SignatureConfiguration configuration = new SignatureConfiguration();
        configuration.setApiKey(System.getenv(prefix + "API_KEY"));
        configuration.setSecretKey(System.getenv(prefix + "API_SECRET"));
        configuration.setPassphrase(System.getenv(prefix + "API_PASSPHRASE"));
        return configuration;
    }

    public String getApiKey() { return apiKey; }
    public SignatureConfiguration setApiKey(String apiKey) { this.apiKey = apiKey == null ? null : apiKey.trim(); return this; }
    public String getSecretKey() { return secretKey; }
    public SignatureConfiguration setSecretKey(String secretKey) { this.secretKey = secretKey == null ? null : secretKey.trim(); return this; }
    public String getPassphrase() { return passphrase; }
    public SignatureConfiguration setPassphrase(String passphrase) { this.passphrase = passphrase == null ? null : passphrase.trim(); return this; }
}
