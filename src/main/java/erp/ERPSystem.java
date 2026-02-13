package erp;

/**
 * Zentrales ERP-System: nimmt Aufträge entgegen und delegiert an die Logistik.
 * Abhängigkeit: {@link LogistikService}
 */
public class ERPSystem {

    private final LogistikService logistik;

    public ERPSystem(LogistikService logistik) {
        this.logistik = logistik;
    }

    /**
     * Verarbeitet einen eingehenden Auftrag:
     * 1. Validierung (Menge > 0)
     * 2. Status auf BESTAETIGT setzen
     * 3. Auslieferung über LogistikService veranlassen
     *
     * @return der verarbeitete Auftrag mit aktuellem Status
     */
    public Auftrag auftragVerarbeiten(Auftrag auftrag) {
        if (auftrag.getMenge() <= 0) {
            auftrag.setStatus(Auftrag.Status.FEHLGESCHLAGEN);
            return auftrag;
        }

        auftrag.setStatus(Auftrag.Status.BESTAETIGT);
        logistik.auftragAusliefern(auftrag);
        return auftrag;
    }
}
