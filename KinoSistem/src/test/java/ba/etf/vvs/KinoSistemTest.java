package ba.etf.vvs;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;

class KinoSistemTest {

    private KinoSistem sistem;

    @BeforeEach
    void priprema() {

        Film film = new Film("Avatar", "SF", 2022);

        Projekcija projekcija = new Projekcija(
                film,
                "Sarajevo",
                LocalDate.of(2026, 12, 21),
                LocalTime.of(15, 0),
                "2D"
        );

        KinoSala sala = new KinoSala(5, 8);

        sistem = new KinoSistem(projekcija, sala);
    }

    @Test
    void testRedovnaCijena2D() {
        assertEquals(8.0, sistem.izracunajCijenu(
                "2D",
                LocalDate.of(2026, 12, 21),
                LocalTime.of(15, 0),
                false
        ), 0.0001);
    }

    @Test
    void testRedovnaCijena3D() {
        assertEquals(9.0, sistem.izracunajCijenu(
                "3D",
                LocalDate.of(2026, 12, 21),
                LocalTime.of(15, 0),
                false
        ), 0.0001);
    }

    @Test
    void testRedovnaCijenaPanorama() {
        assertEquals(10.0, sistem.izracunajCijenu(
                "Panorama",
                LocalDate.of(2026, 12, 21),
                LocalTime.of(15, 0),
                false
        ), 0.0001);
    }

    @Test
    void testStudentskiVikend() {
        assertEquals(7.0, sistem.izracunajCijenu(
                "3D",
                LocalDate.of(2026, 12, 26),
                LocalTime.of(15, 0),
                true
        ), 0.0001);
    }

    @Test
    void testPosljednjiPetak() {
        assertEquals(5.0, sistem.izracunajCijenu(
                "Panorama",
                LocalDate.of(2026, 12, 25),
                LocalTime.of(20, 0),
                false
        ), 0.0001);
    }

    @Test
    void testNevalidnaVrstaProjekcije() {
        assertThrows(IllegalArgumentException.class, () ->
                sistem.izracunajCijenu(
                        "4D",
                        LocalDate.of(2026, 12, 21),
                        LocalTime.of(15, 0),
                        false
                )
        );
    }

    @Test
    void testNevalidnoVrijemePrijeOtvaranja() {
        assertThrows(IllegalArgumentException.class, () ->
                sistem.izracunajCijenu(
                        "2D",
                        LocalDate.of(2026, 12, 21),
                        LocalTime.of(10, 0),
                        false
                )
        );
    }

    @Test
    void testNevalidnoVrijemePoslije22() {
        assertThrows(IllegalArgumentException.class, () ->
                sistem.izracunajCijenu(
                        "2D",
                        LocalDate.of(2026, 12, 21),
                        LocalTime.of(23, 0),
                        false
                )
        );
    }
}