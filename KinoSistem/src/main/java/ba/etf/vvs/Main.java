package ba.etf.vvs;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.util.Scanner;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String[] gradovi = {
                "Sarajevo", "Tuzla", "Mostar"
        };

        Film[] filmovi = {
                new Film("Avatar", "Fantastika", 2022),
                new Film("Interstellar", "Naucna fantastika", 2014),
                new Film("Oppenheimer", "Drama", 2023)
        };

        String[] vrste = {"2D", "3D", "Panorama"};

        System.out.println("============================");
        System.out.println("     DOBRODOSLI U KINO");
        System.out.println("============================");

        // Odabir grada
        System.out.println("\nOdaberite grad:");

        for (int i = 0; i < gradovi.length; i++) {
            System.out.println((i + 1) + ". " + gradovi[i]);
        }

        int grad = scanner.nextInt();

        if (grad < 1 || grad > gradovi.length) {
            System.out.println("Nevalidan odabir grada.");
            return;
        }

        // Odabir filma
        System.out.println("\nOdaberite film:");

        for (int i = 0; i < filmovi.length; i++) {
            System.out.println((i + 1) + ". "
                    + filmovi[i].getNaziv()
                    + " - " + filmovi[i].getZanr()
                    + " (" + filmovi[i].getGodinaProdukcije() + ")");
        }

        int film = scanner.nextInt();

        if (film < 1 || film > filmovi.length) {
            System.out.println("Nevalidan odabir filma.");
            return;
        }

        // Odabir vrste projekcije
        System.out.println("\nOdaberite vrstu projekcije:");

        for (int i = 0; i < vrste.length; i++) {
            System.out.println((i + 1) + ". " + vrste[i]);
        }

        int vrsta = scanner.nextInt();

        if (vrsta < 1 || vrsta > vrste.length) {
            System.out.println("Nevalidna vrsta projekcije.");
            return;
        }

        // Odabir datuma i vremena projekcije
        System.out.println("\nUnesite datum projekcije (YYYY-MM-DD):");
        LocalDate datum = LocalDate.parse(scanner.next());

        System.out.println("Unesite vrijeme projekcije (HH:mm):");
        LocalTime vrijeme = LocalTime.parse(scanner.next());

        Projekcija projekcija = new Projekcija(
                filmovi[film - 1],
                gradovi[grad - 1],
                datum,
                vrijeme,
                vrste[vrsta - 1]
        );

        // Kreiranje kino sale
        KinoSala sala = new KinoSala(5, 8);

        // Simulacija prethodno zauzetih mjesta
        sala.zauzmiMjesto(0, 0);
        sala.zauzmiMjesto(0, 1);
        sala.zauzmiMjesto(1, 3);
        sala.zauzmiMjesto(2, 4);

        KinoSistem sistem = new KinoSistem(projekcija, sala);

        int opcija;

        do {

            System.out.println("\n============================");
            System.out.println("Film: " + projekcija.getFilm().getNaziv());
            System.out.println("Grad: " + projekcija.getGrad());
            System.out.println("Datum: " + projekcija.getDatum());
            System.out.println("Vrijeme: " + projekcija.getVrijeme());
            System.out.println("============================");

            System.out.println("1. Pregled slobodnih mjesta");
            System.out.println("2. Kupovina ulaznica");
            System.out.println("3. Rezervacija ulaznica");
            System.out.println("4. Placanje rezervacije");
            System.out.println("0. Izlaz");

            opcija = scanner.nextInt();

            LocalDateTime sada = LocalDateTime.now();

            sistem.oslobodiIstekleRezervacije(sada);

            switch (opcija) {

                case 1:

                    System.out.println("Broj slobodnih mjesta: "
                            + sala.brojSlobodnihMjesta());

                    System.out.println("\n       PLATNO\n");

                    for (int i = 0; i < 5; i++) {

                        System.out.print((char) ('A' + i) + "  ");

                        for (int j = 0; j < 8; j++) {

                            if (sala.jeSlobodno(i, j)) {
                                System.out.print("[O] ");
                            } else {
                                System.out.print("[X] ");
                            }
                        }

                        System.out.println();
                    }

                    System.out.println("\nO - slobodno");
                    System.out.println("X - zauzeto");

                    break;

                case 2:
                case 3:

                    System.out.println("Unesite broj ulaznica:");
                    int broj = scanner.nextInt();

                    System.out.println(
                            "Imate li vazecu studentsku potvrdu? (da/ne)");

                    boolean student =
                            scanner.next().equalsIgnoreCase("da");

                    System.out.println(
                            "Prihvatate li pravila obrade podataka? (da/ne)");

                    boolean pravila =
                            scanner.next().equalsIgnoreCase("da");

                    RezultatKupovine rezultat = sistem.obradiZahtjev(
                            broj,
                            student,
                            pravila,
                            opcija == 3,
                            LocalDateTime.now()
                    );

                    System.out.println("\n" + rezultat.getPoruka());

                    if (rezultat.isUspjesna()) {

                        System.out.println("Dodijeljena mjesta: "
                                + rezultat.getMjesta());

                        System.out.println("Pojedinacna cijena: "
                                + rezultat.getPojedinacnaCijena() + " KM");

                        System.out.println("Ukupna cijena: "
                                + rezultat.getUkupnaCijena() + " KM");

                        System.out.println("Besplatne kokice: "
                                + (rezultat.isBesplatneKokice()
                                ? "DA" : "NE"));
                    }

                    break;

                case 4:

                    List<Rezervacija> rezervacije =
                            sistem.getRezervacije();

                    if (rezervacije.isEmpty()) {
                        System.out.println("Nema rezervacija.");
                        break;
                    }

                    for (int i = 0; i < rezervacije.size(); i++) {

                        Rezervacija r = rezervacije.get(i);

                        System.out.println((i + 1)
                                + ". Mjesta: " + r.getMjesta()
                                + ", Cijena: " + r.getUkupnaCijena()
                                + " KM, Placena: " + r.isPlacena()
                                + ", Rok: " + r.getRokPlacanja());
                    }

                    System.out.println("Odaberite rezervaciju:");
                    int indeks = scanner.nextInt() - 1;

                    if (sistem.platiRezervaciju(
                            indeks, LocalDateTime.now())) {

                        System.out.println("Rezervacija uspjesno placena.");

                    } else {

                        System.out.println("Placanje nije moguce.");
                    }

                    break;

                case 0:

                    System.out.println("Hvala na posjeti!");
                    break;

                default:

                    System.out.println("Nepoznata opcija.");
            }

        } while (opcija != 0);

        scanner.close();
    }
}