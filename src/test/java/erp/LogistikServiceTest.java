package erp;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit Tests für den LogistikService.
 * LagerVerwaltung wird gemockt - wir testen NUR die Logik des LogistikService.
 *
 * Aufgabe 3
 */
class LogistikServiceTest {

    private LagerVerwaltung lagerMock;
    private LogistikService logistik;

    @BeforeEach
    void setUp() {
        // Arrange (für alle Tests gemeinsam)
        lagerMock = mock(LagerVerwaltung.class);
        logistik = new LogistikService(lagerMock);
    }

    // ═══════════════════════════════════════════
    // Aufgabe 3b: auftragPruefen - Bestand vorhanden
    // ═══════════════════════════════════════════

    @Test
    @Disabled("Nicht implementiert – Aufgabe bearbeiten")
    void sollte_auftrag_als_pruefbar_melden_wenn_bestand_vorhanden() {
    }

    // ═══════════════════════════════════════════
    // Aufgabe 3c: auftragAusliefern - Erfolgsfall
    // ═══════════════════════════════════════════

    @Test
    @Disabled("Nicht implementiert – Aufgabe bearbeiten")
    void sollte_auftrag_versenden_wenn_bestand_vorhanden() {
    }

    // ═══════════════════════════════════════════
    // Aufgabe 3d: auftragAusliefern - Fehlerfall
    // ═══════════════════════════════════════════

    @Test
    @Disabled("Nicht implementiert – Aufgabe bearbeiten")
    void sollte_auftrag_als_fehlgeschlagen_markieren_wenn_kein_bestand() {
    }
}
