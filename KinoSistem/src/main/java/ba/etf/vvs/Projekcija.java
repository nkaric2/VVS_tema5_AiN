package ba.etf.vvs;

import java.time.LocalDate;
import java.time.LocalTime;

public class Projekcija {

    private Film film;
    private String grad;
    private LocalDate datum;
    private LocalTime vrijeme;
    private String vrstaProjekcije;

    public Projekcija(Film film, String grad, LocalDate datum,
                      LocalTime vrijeme, String vrstaProjekcije) {
        this.film = film;
        this.grad = grad;
        this.datum = datum;
        this.vrijeme = vrijeme;
        this.vrstaProjekcije = vrstaProjekcije;
    }

    public Film getFilm() {
        return film;
    }

    public String getGrad() {
        return grad;
    }

    public LocalDate getDatum() {
        return datum;
    }

    public LocalTime getVrijeme() {
        return vrijeme;
    }

    public String getVrstaProjekcije() {
        return vrstaProjekcije;
    }
}