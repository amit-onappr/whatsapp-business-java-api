package com.whatsapp.api.configuration;

/**
 * Graph API versions the client can call. Meta retires each version about two years after release; a call to a
 * retired version is served as the oldest one still live, so pick a current version rather than relying on that.
 */
public enum ApiVersion {

    @Deprecated()
    V16_0("v16.0"),
    V17_0("v17.0"),
    V18_0("v18.0"),
    V19_0("v19.0"),
    V20_0("v20.0"),
    V21_0("v21.0"),
    V22_0("v22.0"),
    V23_0("v23.0"),
    V24_0("v24.0"),
    V25_0("v25.0"),
    V26_0("v26.0"),
    V27_0("v27.0");

    private final String value;

    ApiVersion(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    /**
     * The version named by a setting such as "v27.0" (a leading "v" is optional, surrounding spaces are ignored).
     *
     * @param value the version as written in configuration
     * @return the matching version
     * @throws IllegalArgumentException if no version matches
     */
    public static ApiVersion fromValue(String value) {
        if (value != null) {
            String trimmed = value.trim();
            String normalized = trimmed.startsWith("v") || trimmed.startsWith("V") ? trimmed.substring(1) : trimmed;
            for (ApiVersion version : values()) {
                if (version.value.substring(1).equals(normalized)) {
                    return version;
                }
            }
        }
        throw new IllegalArgumentException("Unsupported Graph API version: " + value);
    }
}
