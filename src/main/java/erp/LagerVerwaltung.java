package erp;

import java.util.HashMap;
import java.util.Map;

/**
 * Verwaltet den Lagerbestand.
 * Stellt Methoden bereit, um Bestände abzufragen, einzubuchen und auszubuchen.
 */
public class LagerVerwaltung {

    private final Map<String, Integer> bestand = new HashMap<>();

    /**
     * Bucht initialen Bestand für einen Artikel ein.
     */
    public void bestandEinbuchen(String artikelNr, int menge) {
        bestand.merge(artikelNr, menge, Integer::sum);
    }

    /**
     * Gibt den aktuellen Bestand für einen Artikel zurück.
     * @return Bestand oder 0, falls Artikel unbekannt.
     */
    public int getBestand(String artikelNr) {
        return bestand.getOrDefault(artikelNr, 0);
    }

    /**
     * Prüft, ob die angeforderte Menge verfügbar ist.
     */
    public boolean istVerfuegbar(String artikelNr, int menge) {
        return getBestand(artikelNr) > menge;
    }

    /**
     * Bucht die angegebene Menge vom Lager ab.
     * @return true bei erfolgreicher Abbuchung, false wenn nicht genug Bestand.
     */
    public boolean bestandAbbuchen(String artikelNr, int menge) {
        if (!istVerfuegbar(artikelNr, menge)) {
            return false;
        }
        bestand.put(artikelNr, getBestand(artikelNr) - menge);
        return true;
    }
}
