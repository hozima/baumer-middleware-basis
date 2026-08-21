package com.baumer.middleware.connector;

import java.util.List;
import java.util.Optional;

/**
 * Ergebnis eines Abrufs ueber einen {@link SourceConnector}.
 * <p>
 * Ergaenzt {@code List<T>} um den Cursor-Wert, den der Aufrufer fuer den
 * naechsten Lauf persistieren muss (siehe {@link FetchContext#resumeToken()}).
 * Ohne dieses Feld musste die aufrufende Schicht bislang selbst wissen, wie
 * sie sich den "naechsten Ausgangspunkt" aus den zurueckgegebenen Datensaetzen
 * herleitet - ein Muster, das beim Referenz-Fachservice (Cloudflare-Analytics-
 * Connector) zu impliziten Annahmen gefuehrt haette.
 *
 * @param items             abgerufene Kandidaten-Datensaetze
 * @param nextResumeToken   Cursor fuer den naechsten Aufruf; leer, wenn die
 *                          Quelle keinen inkrementellen Fortschritt kennt
 * @param completedFully    true, wenn der Connector intern bereits alle
 *                          verfuegbaren Seiten bis zum aktuellen Rand
 *                          abgerufen hat (Pagination wurde vollstaendig
 *                          durchlaufen), false wenn absichtlich vorzeitig
 *                          abgebrochen wurde (z. B. Limit erreicht)
 */
public record FetchResult<T>(
        List<T> items,
        Optional<String> nextResumeToken,
        boolean completedFully
) {
    public static <T> FetchResult<T> of(List<T> items, String nextResumeToken) {
        return new FetchResult<>(items, Optional.ofNullable(nextResumeToken), true);
    }
}
