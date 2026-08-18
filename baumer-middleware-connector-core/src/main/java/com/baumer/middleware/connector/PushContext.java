package com.baumer.middleware.connector;

import java.util.Map;

/**
 * Kontext fuer eine einzelne Uebergabe ueber einen {@link TargetConnector}.
 */
public record PushContext(
        String environment,
        Map<String, String> additionalParameters
) {
    public static PushContext of(String environment) {
        return new PushContext(environment, Map.of());
    }
}
