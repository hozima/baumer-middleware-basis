package com.baumer.middleware.connector;

import java.time.Instant;
import java.util.Map;

/**
 * Kontext fuer einen einzelnen Abruf ueber einen {@link SourceConnector}.
 * Bewusst generisch gehalten (additionalParameters) statt fachlich vorzugreifen -
 * konkrete Fachservices koennen hierueber z. B. die aktive Connector-Environment
 * (live/stage, siehe Lastenheft 3.1.5) oder den Zeitpunkt des letzten Laufs uebergeben.
 */
public record FetchContext(
        String environment,
        Instant sinceLastSuccessfulRun,
        Map<String, String> additionalParameters
) {
    public static FetchContext of(String environment) {
        return new FetchContext(environment, null, Map.of());
    }
}
