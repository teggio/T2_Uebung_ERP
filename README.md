# Übung T2 – Unit Testing & Integration Testing

Mini-ERP-Projekt für die praktische Übung zu Unit- und Integrationstests.

---

## Voraussetzungen

- **Java (JDK 25)** – entweder `JAVA_HOME` setzen oder `java` im `PATH`
- **Maven** – muss **lokal installiert** sein

### Maven installieren

Maven wird nicht mit dem Projekt mitgeliefert. Installation je nach System:

- **Anleitung (alle Plattformen):** [Apache Maven – Installation](https://maven.apache.org/install.html)
- **macOS (Homebrew):** `brew install maven`
- **Linux (Beispiele):** `sudo apt install maven` (Debian/Ubuntu) bzw. `sudo dnf install maven` (Fedora)

Kontrolle in einem neuen Terminal:

```bash
mvn -v
```

---

## Projekt bauen

Im Projektordner (dort, wo die `pom.xml` liegt):

```bash
mvn compile
```

Übersetzt den Quellcode unter `src/main/java/`.

Sauberer Rebuild (alte Build-Artefakte löschen und neu kompilieren):

```bash
mvn clean compile
```

---

## Tests ausführen

### Nur Unit-Tests

```bash
mvn test
```

Führt alle Unit-Tests aus (z. B. `*Test.java`). Tests, die noch nicht implementiert sind, sind mit `@Disabled` markiert und erscheinen als „Skipped“. Ziel der Übung: `@Disabled` entfernen und Tests so implementieren, dass alle grün sind.

### Unit- und Integrationstests

```bash
mvn verify
```

Führt zuerst die Unit-Tests aus, danach die Integrationstests (z. B. `*IT.java`). Nur wenn die Unit-Tests erfolgreich sind, laufen die Integrationstests.

---

## Übersicht

| Befehl            | Aktion                                      |
|-------------------|---------------------------------------------|
| `mvn compile`     | Projekt kompilieren                         |
| `mvn test`        | Unit-Tests ausführen                        |
| `mvn verify`      | Unit- und Integrationstests ausführen      |
| `mvn clean test`  | Sauber bauen und Unit-Tests ausführen       |
