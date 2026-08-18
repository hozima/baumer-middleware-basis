package com.baumer.middleware.connector;

/**
 * Ergebnis einer Uebergabe an ein Zielsystem ueber einen {@link TargetConnector}.
 * referenceId ermoeglicht die spaetere Statusabfrage via checkStatus() -
 * bei rein "blind" schreibenden Zielsystemen (wie im aktuellen Prototyp-Export)
 * kann referenceId leer bleiben, das Feld existiert aber bewusst, um diesen
 * Fall NICHT zum Normalfall werden zu lassen (siehe Lastenheft 3.1.2).
 */
public record PushResult(
        boolean accepted,
        String referenceId,
        String message
) {
}
