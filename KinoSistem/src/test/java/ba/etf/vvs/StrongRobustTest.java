package ba.etf.vvs;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.Arguments;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.stream.Stream;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class StrongRobustTest {

    private KinoSistem sistem;

    @BeforeEach
    void priprema() {
        Film film = new Film("Avatar", "SF", 2022);

        Projekcija projekcija = new Projekcija(
                film, "Sarajevo",
                LocalDate.of(2026, 12, 28),
                LocalTime.of(15, 0), "2D"
        );

        KinoSala sala = new KinoSala(5, 8);
        sistem = new KinoSistem(projekcija, sala);
    }

    static Stream<Arguments> testniPodaci() {

        String[] projekcije = {
                "2D", "3D", "Panorama", "4D", null
        };

        LocalDate[] datumi = {
                LocalDate.of(2026, 12, 26),
                LocalDate.of(2026, 12, 25),
                LocalDate.of(2026, 12, 28),
                null
        };

        LocalTime[] vremena = {
                LocalTime.of(15, 0),
                LocalTime.of(20, 0),
                LocalTime.of(10, 0),
                LocalTime.of(23, 0),
                null
        };

        Boolean[] studenti = {
                true, false, null
        };

        List<Arguments> testovi = new ArrayList<>();

        int brojac = 1;

        for (String projekcija : projekcije) {
            for (LocalDate datum : datumi) {
                for (LocalTime vrijeme : vremena) {
                    for (Boolean student : studenti) {

                        Double ocekivanaCijena =
                                odrediOcekivanuCijenu(
                                        projekcija,
                                        datum,
                                        vrijeme,
                                        student
                                );

                        testovi.add(Arguments.of(
                                "SR" + brojac,
                                projekcija,
                                datum,
                                vrijeme,
                                student,
                                ocekivanaCijena
                        ));

                        brojac++;
                    }
                }
            }
        }

        return testovi.stream();
    }

    static Double odrediOcekivanuCijenu(
            String projekcija,
            LocalDate datum,
            LocalTime vrijeme,
            Boolean student
    ) {

        // Provjera nevalidnih klasa

        if (projekcija == null ||
                datum == null ||
                vrijeme == null ||
                student == null) {
            return null;
        }

        if (projekcija.equals("4D")) {
            return null;
        }

        if (vrijeme.isBefore(LocalTime.of(12, 0)) ||
                vrijeme.isAfter(LocalTime.of(22, 0))) {
            return null;
        }

        // Studentski vikend

        if (datum.equals(LocalDate.of(2026, 12, 26))
                && student) {
            return 7.0;
        }

        // Akcija posljednjeg petka

        if (datum.equals(LocalDate.of(2026, 12, 25))
                && !vrijeme.isBefore(LocalTime.of(19, 0))) {
            return 5.0;
        }

        // Redovne cijene

        return switch (projekcija) {
            case "2D" -> 8.0;
            case "3D" -> 9.0;
            case "Panorama" -> 10.0;
            default -> throw new AssertionError(
                    "Nepredvidjena vrsta projekcije"
            );
        };
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("testniPodaci")
    void testStrongRobust(
            String oznaka,
            String vrstaProjekcije,
            LocalDate datum,
            LocalTime vrijeme,
            Boolean student,
            Double ocekivanaCijena
    ) {

        if (ocekivanaCijena == null) {

            assertThrows(IllegalArgumentException.class,
                    () -> sistem.izracunajCijenu(
                            vrstaProjekcije,
                            datum,
                            vrijeme,
                            student
                    ));

        } else {

            double stvarnaCijena = sistem.izracunajCijenu(
                    vrstaProjekcije,
                    datum,
                    vrijeme,
                    student
            );

            assertEquals(ocekivanaCijena,
                    stvarnaCijena, 0.0001);
        }
    }
}