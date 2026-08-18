package com.baumer.middleware.connector;

import java.util.Optional;

/**
 * Abstraktion fuer die Anbindung eines Zielsystems (z. B. SAP Commerce Cloud, ein CRM, ...).
 * <p>
 * Deckt insbesondere die Rueckmeldefaehigkeit aus Lastenheft 3.1.2/3.2.4 ab: der im
 * Topic-Service-Prototyp identifizierte blinde Fleck (Export ohne Rueckkanal) soll sich
 * in der neuen Basis nicht wiederholen. checkStatus() ist bewusst optional/nachtraeglich
 * aufrufbar, damit auch asynchrone Zielsysteme (z. B. "Importer laeuft auf eigenem
 * Zeitplan") abgebildet werden koennen.
 *
 * @param <T> Format der an das Zielsystem zu uebergebenden Nutzdaten
 */
public interface TargetConnector<T> {

    /**
     * Uebergibt einen Datensatz an das Zielsystem.
     *
     * @param payload zu uebertragende Nutzdaten
     * @param context Umgebung/Zusatzinformationen fuer diese Uebertragung
     * @return Ergebnis inkl. einer Referenz-ID, ueber die spaeter der Status abgefragt werden kann
     * @throws ConnectorException wenn die Uebergabe fehlschlaegt
     */
    PushResult push(T payload, PushContext context) throws ConnectorException;

    /**
     * Fragt den Verarbeitungsstatus einer zuvor uebergebenen Referenz beim Zielsystem ab,
     * sofern das Zielsystem das unterstuetzt. Ein leeres Optional bedeutet: Status (noch)
     * nicht ermittelbar, nicht zwingend "fehlgeschlagen".
     */
    Optional<DeliveryStatus> checkStatus(String referenceId);
}
