package com.baumer.middleware.connector;

import java.util.Map;
import java.util.Optional;

/**
 * Kontext fuer einen einzelnen Abruf ueber einen {@link SourceConnector}.
 * <p>
 * HISTORIE: urspruenglich als {@code Instant sinceLastSuccessfulRun}
 * modelliert. Beim ersten Referenz-Fachservice (Cloudflare-Analytics-
 * Connector) zeigte sich, dass nicht jede Quelle zeitbasiert inkrementell
 * abrufbar ist - der dortige Cursor ist eine monoton steigende D1-rowid
 * (kein Zeitstempel, u.a. weil mehrere Zeilen denselben fetched_at-Wert
 * teilen koennen). Deshalb jetzt ein opaker, quellen-interpretierter
 * resumeToken: eine zeitbasierte Quelle (z. B. ContentServ) kann dort
 * weiterhin einen ISO-Instant-String ablegen, eine cursor-basierte Quelle
 * einen numerischen Cursor - die Basis erzwingt kein Format.
 */
public record FetchContext(
        String environment,
        Optional<String> resumeToken,
        Map<String, String> additionalParameters
) {
    public static FetchContext of(String environment) {
        return new FetchContext(environment, Optional.empty(), Map.of());
    }

    public static FetchContext resumingFrom(String environment, String resumeToken) {
        return new FetchContext(environment, Optional.ofNullable(resumeToken), Map.of());
    }
}
