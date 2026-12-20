package ba.etf.vvs;

import java.time.LocalDateTime;
import java.util.List;

public class Rezervacija {

    private Projekcija projekcija;
    private List<String> mjesta;
    private boolean placena;
    private double ukupnaCijena;

    public Rezervacija(Projekcija projekcija, List<String> mjesta,
                       double ukupnaCijena) {
        this.projekcija = projekcija;
        this.mjesta = List.copyOf(mjesta);
        this.ukupnaCijena = ukupnaCijena;
        this.placena = false;
    }

    public Projekcija getProjekcija() {
        return projekcija;
    }

    public List<String> getMjesta() {
        return mjesta;
    }

    public boolean isPlacena() {
        return placena;
    }

    public double getUkupnaCijena() {
        return ukupnaCijena;
    }

    public LocalDateTime getRokPlacanja() {
        return LocalDateTime.of(
                projekcija.getDatum(),
                projekcija.getVrijeme()
        ).minusHours(5);
    }

    public boolean jeIstekla(LocalDateTime trenutnoVrijeme) {
        return !placena &&
                !trenutnoVrijeme.isBefore(getRokPlacanja());
    }

    public boolean plati(LocalDateTime trenutnoVrijeme) {
        if (placena || jeIstekla(trenutnoVrijeme)) {
            return false;
        }

        placena = true;
        return true;
    }
}