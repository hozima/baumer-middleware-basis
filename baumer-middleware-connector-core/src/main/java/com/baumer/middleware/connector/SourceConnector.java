package com.baumer.middleware.connector;

/**
 * Abstraktion fuer die Anbindung eines Quellsystems (z. B. ContentServ, ein CRM, ...).
 * <p>
 * Ein Fachservice implementiert dieses Interface fuer sein konkretes Quellsystem.
 * Merge-Logik, Persistenz und API-Schicht des Fachservice duerfen NICHT von der
 * konkreten Implementierung abhaengen (siehe Lastenheft 3.1.1).
 *
 * @param <T> Rohformat der vom Quellsystem gelieferten Datensaetze (z. B. ein XML-DTO)
 */
public interface SourceConnector<T> {

    /**
     * Ruft Kandidaten-Datensaetze aus dem Quellsystem ab.
     * Muss wiederholbar und moeglichst inkrementell sein (siehe Lastenheft 3.2.1) -
     * ein Vollabzug bei jedem Aufruf ist nicht vorausgesetzt.
     *
     * @param context Umgebung/Filterkriterien fuer diesen Abruf (z. B. aktive Connector-Environment,
     *                Resume-Token des letzten erfolgreichen Laufs)
     * @return Kandidaten-Rohdatensaetze plus Cursor fuer den naechsten Lauf
     * @throws ConnectorException wenn der Abruf fehlschlaegt (siehe {@link ConnectorException} fuer
     *                            die Unterscheidung retrybar/nicht-retrybar)
     */
    FetchResult<T> fetchCandidates(FetchContext context) throws ConnectorException;

    /**
     * Klassifiziert einen abgerufenen Rohdatensatz (z. B. nach Typ), bevor er
     * an die fachliche Merge-Logik des Fachservice weitergereicht wird.
     */
    ImportClassification classify(T raw);
}
