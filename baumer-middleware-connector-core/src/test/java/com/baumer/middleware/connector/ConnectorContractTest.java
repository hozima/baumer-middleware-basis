package com.baumer.middleware.connector;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Zeigt, dass sich eine eigene SourceConnector-/TargetConnector-Implementierung
 * anschliessen laesst, ohne dass die Basis-Abstraktion selbst etwas ueber die
 * konkrete Fachlichkeit wissen muss. Dient als Referenz fuer das "Hello-Connector-Service"
 * aus dem Prototyp-Konzept.
 */
class ConnectorContractTest {

    @Test
    void sourceConnectorFetchesAndClassifiesCandidates() throws ConnectorException {
        SourceConnector<String> connector = new InMemorySourceConnector(List.of("topic-1", "product-2"));

        FetchResult<String> result = connector.fetchCandidates(FetchContext.of("dev"));

        assertThat(result.items()).containsExactly("topic-1", "product-2");
        assertThat(connector.classify("topic-1").category()).isEqualTo("TOPIC");
        assertThat(connector.classify("product-2").category()).isEqualTo("PRODUCT");
    }

    @Test
    void targetConnectorReportsPendingStatusUntilResolved() throws ConnectorException {
        TargetConnector<String> connector = new InMemoryTargetConnector();

        PushResult result = connector.push("payload-1", PushContext.of("dev"));

        assertThat(result.accepted()).isTrue();
        assertThat(connector.checkStatus(result.referenceId()))
                .contains(DeliveryStatus.PENDING);
    }

    /** Triviale Testimplementierung - kein Netzwerk, keine externe Abhaengigkeit. */
    private static class InMemorySourceConnector implements SourceConnector<String> {
        private final List<String> data;

        InMemorySourceConnector(List<String> data) {
            this.data = data;
        }

        @Override
        public FetchResult<String> fetchCandidates(FetchContext context) {
            return FetchResult.of(data, null);
        }

        @Override
        public ImportClassification classify(String raw) {
            String category = raw.startsWith("topic") ? "TOPIC" : "PRODUCT";
            return ImportClassification.accepted(category);
        }
    }

    private static class InMemoryTargetConnector implements TargetConnector<String> {
        @Override
        public PushResult push(String payload, PushContext context) {
            return new PushResult(true, "ref-1", "accepted");
        }

        @Override
        public Optional<DeliveryStatus> checkStatus(String referenceId) {
            return Optional.of(DeliveryStatus.PENDING);
        }
    }
}
