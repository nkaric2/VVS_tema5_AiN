package ba.etf.vvs;

import java.util.List;

public class RezultatKupovine {

    private boolean uspjesna;
    private String poruka;
    private List<String> mjesta;
    private double pojedinacnaCijena;
    private double ukupnaCijena;
    private boolean besplatneKokice;

    public RezultatKupovine(boolean uspjesna, String poruka,
                            List<String> mjesta,
                            double pojedinacnaCijena,
                            double ukupnaCijena,
                            boolean besplatneKokice) {

        this.uspjesna = uspjesna;
        this.poruka = poruka;
        this.mjesta = List.copyOf(mjesta);
        this.pojedinacnaCijena = pojedinacnaCijena;
        this.ukupnaCijena = ukupnaCijena;
        this.besplatneKokice = besplatneKokice;
    }

    public boolean isUspjesna() {
        return uspjesna;
    }

    public String getPoruka() {
        return poruka;
    }

    public List<String> getMjesta() {
        return mjesta;
    }

    public double getPojedinacnaCijena() {
        return pojedinacnaCijena;
    }

    public double getUkupnaCijena() {
        return ukupnaCijena;
    }

    public boolean isBesplatneKokice() {
        return besplatneKokice;
    }
}