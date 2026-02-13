package erp;

/**
 * Repräsentiert einen Artikel im Lagersystem.
 */
public class Artikel {

    private final String artikelNr;
    private final String bezeichnung;

    public Artikel(String artikelNr, String bezeichnung) {
        this.artikelNr = artikelNr;
        this.bezeichnung = bezeichnung;
    }

    public String getArtikelNr() {
        return artikelNr;
    }

    public String getBezeichnung() {
        return bezeichnung;
    }

    @Override
    public String toString() {
        return artikelNr + " - " + bezeichnung;
    }
}
