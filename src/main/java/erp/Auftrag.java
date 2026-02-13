package erp;

/**
 * Repräsentiert einen Kundenauftrag.
 */
public class Auftrag {

    public enum Status { NEU, BESTAETIGT, VERSENDET, FEHLGESCHLAGEN }

    private final String auftragNr;
    private final String artikelNr;
    private final int menge;
    private Status status;

    public Auftrag(String auftragNr, String artikelNr, int menge) {
        this.auftragNr = auftragNr;
        this.artikelNr = artikelNr;
        this.menge = menge;
        this.status = Status.NEU;
    }

    public String getAuftragNr() {
        return auftragNr;
    }

    public String getArtikelNr() {
        return artikelNr;
    }

    public int getMenge() {
        return menge;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Auftrag " + auftragNr + " [" + artikelNr + " x" + menge + "] → " + status;
    }
}
