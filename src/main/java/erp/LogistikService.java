package erp;

/**
 * Logistik-Service: prüft Verfügbarkeit und veranlasst die Ausbuchung.
 * Abhängigkeit: {@link LagerVerwaltung}
 */
public class LogistikService {

    private final LagerVerwaltung lager;

    public LogistikService(LagerVerwaltung lager) {
        this.lager = lager;
    }

    /**
     * Prüft, ob ein Auftrag logistisch erfüllbar ist (= Bestand vorhanden).
     */
    public boolean auftragPruefen(Auftrag auftrag) {
        return lager.istVerfuegbar(auftrag.getArtikelNr(), auftrag.getMenge());
    }

    /**
     * Versucht, den Auftrag auszuliefern:
     * 1. Bestand prüfen
     * 2. Bestand abbuchen
     * 3. Auftragsstatus setzen
     *
     * @return true wenn erfolgreich versendet, false sonst.
     */
    public boolean auftragAusliefern(Auftrag auftrag) {
        if (!auftragPruefen(auftrag)) {
            auftrag.setStatus(Auftrag.Status.FEHLGESCHLAGEN);
            return false;
        }

        boolean abgebucht = lager.bestandAbbuchen(
                auftrag.getArtikelNr(), auftrag.getMenge());

        if (abgebucht) {
            auftrag.setStatus(Auftrag.Status.VERSENDET);
            return true;
        } else {
            auftrag.setStatus(Auftrag.Status.FEHLGESCHLAGEN);
            return false;
        }
    }
}
