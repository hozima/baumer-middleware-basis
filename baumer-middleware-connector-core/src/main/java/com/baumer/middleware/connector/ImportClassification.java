package com.baumer.middleware.connector;

/**
 * Klassifikation eines vom Quellsystem abgerufenen Rohdatensatzes, bevor er an die
 * fachliche Merge-Logik weitergereicht wird. Analog zur im Prototyp bewaehrten
 * Klassifizierung TOPIC/PRODUCT/ASSET, hier bewusst fachlich neutral gehalten:
 * die konkreten Kategorien definiert der jeweilige Fachservice selbst ueber das
 * category-Feld, die Basis erzwingt keine feste Enum-Liste.
 */
public record ImportClassification(
        String category,
        boolean rejected,
        String rejectionReason
) {
    public static ImportClassification accepted(String category) {
        return new ImportClassification(category, false, null);
    }

    public static ImportClassification rejected(String category, String reason) {
        return new ImportClassification(category, true, reason);
    }
}
