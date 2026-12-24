package com.whatsapp.api.configuration;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ApiVersionTest {

    @Test
    void readsVersionsAsWrittenInConfiguration() {
        assertEquals(ApiVersion.V27_0, ApiVersion.fromValue("v27.0"));
        assertEquals(ApiVersion.V27_0, ApiVersion.fromValue(" 27.0 "));
        assertEquals(ApiVersion.V22_0, ApiVersion.fromValue("V22.0"));
        assertEquals("v27.0", ApiVersion.V27_0.getValue());
    }

    @Test
    void refusesUnknownVersions() {
        assertThrows(IllegalArgumentException.class, () -> ApiVersion.fromValue("v28.0"));
        assertThrows(IllegalArgumentException.class, () -> ApiVersion.fromValue("27"));
        assertThrows(IllegalArgumentException.class, () -> ApiVersion.fromValue(""));
        assertThrows(IllegalArgumentException.class, () -> ApiVersion.fromValue(null));
    }
}
