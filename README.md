# Baumer Middleware Basis-Applikation — Prototyp

Prototyp der im Lastenheft "Baumer Middleware-Basis-Applikation und CMS-/Topic-Service"
beschriebenen Plattform-Basis (Kapitel 3.1). Zweck: das Connector-Pattern und die
Modulstruktur praktisch erproben, nicht den Topic Service nachbauen.

## Voraussetzungen (lokal)

- JDK 21
- Maven 3.9+
- Zugriff auf Maven Central (in dieser Sandbox nicht gegeben — deshalb hier nur
  angelegt, nicht gebaut)

## Bauen und Testen

```bash
mvn clean install
```

Das sollte `baumer-middleware-connector-core` bauen und den Contract-Test
(`ConnectorContractTest`) grün laufen lassen.

## Aktueller Stand (Ausbaustufe 1)

- `baumer-middleware-parent` — Parent-POM (Java 21, Spring Boot 3.3.5 als
  Dependency-Management, noch ungenutzt in Ausbaustufe 1)
- `baumer-middleware-connector-core` — `SourceConnector<T>` / `TargetConnector<T>`,
  bewusst ohne Spring-Abhängigkeit, damit die Abstraktion eigenständig testbar bleibt
  und nicht versehentlich an ein Framework-Detail gekoppelt wird

## Nächste Schritte (Vorschlag)

1. **`baumer-middleware-observability-starter`**: Spring-Boot-Autoconfiguration für
   Actuator-Defaults, strukturiertes Logging, Correlation-ID-Filter (Servlet-Filter,
   der eine `X-Correlation-Id` erzeugt/durchreicht und ins Logging-MDC schreibt).
2. **Referenz-Fachservice** ("hello-connector-service"): eigenes Maven-Modul außerhalb
   dieses Basis-Repos, das `baumer-middleware-connector-core` als Dependency einbindet,
   eine eigene `SourceConnector`-Implementierung gegen eine Mock-API schreibt und per
   Spring Boot als eigenständiger Dienst lauffähig ist. Das ist der eigentliche
   "Beweis", dass das Muster trägt.
3. Danach inkrementell: `error-handling-starter`, `security-starter`,
   `config-starter`, `persistence-conventions`, `openapi-starter` — jeweils erst dann,
   wenn das Referenz-Fachservice den jeweiligen Bedarf konkret zeigt, nicht auf Vorrat.

## Veröffentlichen in der GitLab-Maven-Registry

Einmalig einzurichten (siehe `settings.xml.template` für die genauen Schritte):

1. In GitLab unter *Settings → Repository → Deploy tokens* einen Token mit
   Scopes `read_package_registry` + `write_package_registry` anlegen.
2. `settings.xml.template` nach `~/.m2/settings.xml` kopieren (bzw. dort den
   `<server>`-Block ergänzen) und `<DEPLOY_TOKEN_NAME>`/`<DEPLOY_TOKEN_VALUE>`
   eintragen — diese Datei bleibt lokal, nicht ins Git-Repo einchecken.
3. In `pom.xml` unter `<distributionManagement>` `<GITLAB_HOST>` und
   `<PROJECT_ID>` durch die echten Werte ersetzen (Projekt-ID steht auf der
   GitLab-Projektstartseite direkt unter dem Projektnamen).

Danach veröffentlicht

```bash
mvn clean deploy
```

`baumer-middleware-connector-core` in der GitLab-Maven-Registry des Projekts,
statt es nur lokal in `~/.m2` zu installieren.

## Bezug zum Lastenheft

Dieser Prototyp deckt Anforderung 3.1.1 (Connector-Abstraktion) sowie einen Teil von
3.1.2 (Rückmeldefähigkeit via `checkStatus()`) ab. Erkenntnisse aus dem weiteren Ausbau
sollten in Anhang 9.1/9.4 des Lastenhefts zurückfließen.
