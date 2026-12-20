package ba.etf.vvs;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

public class KinoSistem {

    private Projekcija projekcija;
    private KinoSala sala;
    private List<Rezervacija> rezervacije;

    public KinoSistem(Projekcija projekcija, KinoSala sala) {
        this.projekcija = projekcija;
        this.sala = sala;
        this.rezervacije = new ArrayList<>();
    }

    // Provjera da li je datum posljednji petak u mjesecu
    public boolean jePosljednjiPetak(LocalDate datum) {

        return datum.getDayOfWeek() == DayOfWeek.FRIDAY
                && datum.plusDays(7).getMonth() != datum.getMonth();
    }

    // Provjera studentskog vikenda
    public boolean jeStudentskiVikend(LocalDate datum,
                                      boolean student) {

        return student &&
                (datum.getDayOfWeek() == DayOfWeek.SATURDAY
                        || datum.getDayOfWeek() == DayOfWeek.SUNDAY);
    }

    // Obracun pojedinacne cijene ulaznice
    public double izracunajCijenu(String vrstaProjekcije,
                                  LocalDate datum,
                                  LocalTime vrijeme,
                                  Boolean student) {

        if (vrstaProjekcije == null || datum == null
                || vrijeme == null || student == null) {
            throw new IllegalArgumentException("Nevalidni podaci.");
        }

        double cijena;

        switch (vrstaProjekcije) {
            case "2D":
                cijena = 8;
                break;

            case "3D":
                cijena = 9;
                break;

            case "Panorama":
                cijena = 10;
                break;

            default:
                throw new IllegalArgumentException(
                        "Nepoznata vrsta projekcije.");
        }

        if (vrijeme.isBefore(LocalTime.of(12, 0)) || vrijeme.isAfter(LocalTime.of(22, 0))) {
            throw new IllegalArgumentException(
                    "Nevalidno vrijeme projekcije.");
        }

        if (jeStudentskiVikend(datum, student)) {
            return 7;
        }

        if (jePosljednjiPetak(datum)
                && !vrijeme.isBefore(LocalTime.of(19, 0))) {
            return 5;
        }

        return cijena;
    }

    // Oslobadjanje mjesta kojima je istekla rezervacija
    public void oslobodiIstekleRezervacije(
            LocalDateTime trenutnoVrijeme) {

        Iterator<Rezervacija> iterator = rezervacije.iterator();

        while (iterator.hasNext()) {

            Rezervacija r = iterator.next();

            if (r.jeIstekla(trenutnoVrijeme)) {

                for (String mjesto : r.getMjesta()) {

                    int red = mjesto.charAt(0) - 'A';
                    int kolona =
                            Integer.parseInt(mjesto.substring(1)) - 1;

                    sala.oslobodiMjesto(red, kolona);
                }

                iterator.remove();
            }
        }
    }

    // Pomocna metoda za neuspjesan zahtjev
    private RezultatKupovine neuspjeh(String poruka) {

        return new RezultatKupovine(
                false, poruka, List.of(), 0, 0, false);
    }

    // Obrada zahtjeva za kupovinu ili rezervaciju
    public RezultatKupovine obradiZahtjev(
            Integer brojUlaznica,
            Boolean student,
            Boolean prihvacenaPravila,
            Boolean rezervacija,
            LocalDateTime trenutnoVrijeme) {

        // Provjera null vrijednosti
        if (brojUlaznica == null || student == null
                || prihvacenaPravila == null
                || rezervacija == null
                || trenutnoVrijeme == null) {

            return neuspjeh("Nevalidni ulazni podaci.");
        }

        // Minimalno 1, maksimalno 5 ulaznica
        if (brojUlaznica < 1 || brojUlaznica > 5) {
            return neuspjeh("Dozvoljeno je od 1 do 5 ulaznica.");
        }

        // Prihvatanje pravila obrade podataka
        if (!prihvacenaPravila) {
            return neuspjeh("Morate prihvatiti pravila obrade podataka.");
        }

        // Provjera radnog vremena prodaje
        LocalTime vrijemeZahtjeva = trenutnoVrijeme.toLocalTime();

        if (vrijemeZahtjeva.isBefore(LocalTime.of(12, 0))
                || vrijemeZahtjeva.isAfter(LocalTime.of(22, 30))) {

            return neuspjeh("Prodaja ulaznica trenutno nije moguca.");
        }

        LocalDateTime terminProjekcije = LocalDateTime.of(
                projekcija.getDatum(),
                projekcija.getVrijeme()
        );

        // Projekcija ne smije biti zapoceta
        if (!trenutnoVrijeme.isBefore(terminProjekcije)) {
            return neuspjeh("Projekcija je vec zapocela.");
        }

        // Rezervacija mora biti vise od 5 sati prije projekcije
        if (rezervacija && !trenutnoVrijeme.isBefore(
                terminProjekcije.minusHours(5))) {

            return neuspjeh("Prekasno za rezervaciju ulaznica.");
        }

        double cijena;

        try {
            cijena = izracunajCijenu(
                    projekcija.getVrstaProjekcije(),
                    projekcija.getDatum(),
                    projekcija.getVrijeme(),
                    student
            );
        } catch (IllegalArgumentException e) {
            return neuspjeh(e.getMessage());
        }

        // Oslobadjanje isteklih rezervacija
        oslobodiIstekleRezervacije(trenutnoVrijeme);

        // Pronalaženje slobodnih susjednih mjesta
        List<String> mjesta =
                sala.pronadjiSusjednaMjesta(brojUlaznica);

        if (mjesta.isEmpty()) {
            return neuspjeh("Nema dovoljno susjednih slobodnih mjesta.");
        }

        // Zauzimanje pronadjenih mjesta
        for (String mjesto : mjesta) {

            int red = mjesto.charAt(0) - 'A';
            int kolona =
                    Integer.parseInt(mjesto.substring(1)) - 1;

            sala.zauzmiMjesto(red, kolona);
        }

        double ukupnaCijena = cijena * brojUlaznica;

        boolean kokice = jeStudentskiVikend(
                projekcija.getDatum(), student);

        // Evidentiranje rezervacije
        if (rezervacija) {

            rezervacije.add(new Rezervacija(
                    projekcija, mjesta, ukupnaCijena));

            return new RezultatKupovine(
                    true,
                    "Rezervacija uspjesna.",
                    mjesta,
                    cijena,
                    ukupnaCijena,
                    kokice
            );
        }

        return new RezultatKupovine(
                true,
                "Kupovina uspjesna.",
                mjesta,
                cijena,
                ukupnaCijena,
                kokice
        );
    }

    public List<Rezervacija> getRezervacije() {
        return List.copyOf(rezervacije);
    }

    public boolean platiRezervaciju(int indeks,
                                    LocalDateTime trenutnoVrijeme) {

        if (trenutnoVrijeme == null) {
            return false;
        }

        if (indeks < 0 || indeks >= rezervacije.size()) {
            return false;
        }

        LocalTime vrijeme = trenutnoVrijeme.toLocalTime();

        if (vrijeme.isBefore(LocalTime.of(12, 0))
                || vrijeme.isAfter(LocalTime.of(22, 30))) {
            return false;
        }

        return rezervacije.get(indeks).plati(trenutnoVrijeme);
    }
}