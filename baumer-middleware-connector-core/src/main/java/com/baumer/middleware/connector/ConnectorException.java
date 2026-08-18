package com.baumer.middleware.connector;

/**
 * Einheitliche Fehlerklasse fuer Connector-Implementierungen (siehe Lastenheft 3.1.2).
 * Jeder Fehler wird explizit als retrybar oder nicht-retrybar eingestuft, damit die
 * (spaeter folgende) Error-Handling-Basis darauf eine einheitliche Retry-Strategie
 * aufsetzen kann, ohne dass jeder Fachservice das selbst entscheiden muss.
 */
public class ConnectorException extends Exception {

    private final boolean retryable;

    public ConnectorException(String message, boolean retryable) {
        super(message);
        this.retryable = retryable;
    }

    public ConnectorException(String message, Throwable cause, boolean retryable) {
        super(message, cause);
        this.retryable = retryable;
    }

    public boolean isRetryable() {
        return retryable;
    }
}
