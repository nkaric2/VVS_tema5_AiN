package ba.etf.vvs;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.Arguments;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class WeakRobustTest {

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

        LocalDate ponedjeljak = LocalDate.of(2026, 12, 28);
        LocalDate subota = LocalDate.of(2026, 12, 26);
        LocalDate petak = LocalDate.of(2026, 12, 25);

        LocalTime vrijeme15 = LocalTime.of(15, 0);
        LocalTime vrijeme20 = LocalTime.of(20, 0);

        return Stream.of(

                // Validni testni slucajevi

                Arguments.of("WR1", "2D", ponedjeljak,
                        vrijeme15, false, 8.0),

                Arguments.of("WR2", "3D", subota,
                        vrijeme15, true, 7.0),

                Arguments.of("WR3", "Panorama", petak,
                        vrijeme20, false, 5.0),

                // Nevalidna vrsta projekcije

                Arguments.of("WR4", "4D", ponedjeljak,
                        vrijeme15, false, null),

                Arguments.of("WR5", null, ponedjeljak,
                        vrijeme15, false, null),

                // Nevalidan datum

                Arguments.of("WR6", "2D", null,
                        vrijeme15, false, null),

                // Nevalidno vrijeme

                Arguments.of("WR7", "2D", ponedjeljak,
                        LocalTime.of(10, 0), false, null),

                Arguments.of("WR8", "2D", ponedjeljak,
                        LocalTime.of(23, 0), false, null),

                Arguments.of("WR9", "2D", ponedjeljak,
                        null, false, null),

                // Nevalidan studentski status

                Arguments.of("WR10", "2D", ponedjeljak,
                        vrijeme15, null, null)
        );
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("testniPodaci")
    void testWeakRobust(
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