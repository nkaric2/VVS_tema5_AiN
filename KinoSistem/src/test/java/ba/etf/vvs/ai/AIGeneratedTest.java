package ba.etf.vvs.ai;

import ba.etf.vvs.Film;
import ba.etf.vvs.Projekcija;
import ba.etf.vvs.KinoSala;
import ba.etf.vvs.KinoSistem;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class AIGeneratedTest {
    private KinoSistem sistem;

    @BeforeEach
    void priprema() {
        Film film = new Film("Avatar", "SF", 2022);
        Projekcija projekcija = new Projekcija(film, "Sarajevo",
                LocalDate.of(2026, 12, 21), LocalTime.of(15, 0), "2D");
        sistem = new KinoSistem(projekcija, new KinoSala(5, 8));
    }
    private static final double DELTA = 0.000001;

    // ==========================================
    // TESTOVI SA VALIDNIM ULAZNIM PARAMETRIMA
    // ==========================================

    @ParameterizedTest(name = "{0} - {1}")
    @MethodSource("validniTestniSlucajevi")
    void testValidnogObracunaCijene(
            String id,
            String opis,
            String vrstaProjekcije,
            LocalDate datum,
            LocalTime vrijeme,
            Boolean student,
            double ocekivanaCijena) {

        double stvarnaCijena =
                sistem.izracunajCijenu(
                        vrstaProjekcije,
                        datum,
                        vrijeme,
                        student
                );

        assertEquals(
                ocekivanaCijena,
                stvarnaCijena,
                DELTA,
                id + ": " + opis
        );
    }

    static Stream<Arguments> validniTestniSlucajevi() {
        return Stream.of(

                // Redovne cijene

                validan("TC01", "Redovna cijena 2D",
                        "2D", "2026-12-14", "15:00",
                        false, 8.0),

                validan("TC02", "Redovna cijena 3D",
                        "3D", "2026-12-14", "15:00",
                        false, 9.0),

                validan("TC03", "Redovna cijena Panorama",
                        "Panorama", "2026-12-14", "15:00",
                        false, 10.0),
                validan("TC04", "Student radnim danom",
                        "2D", "2026-12-14", "15:00",
                        true, 8.0),

                validan("TC05", "Petak koji nije posljednji",
                        "3D", "2026-12-18", "20:00",
                        false, 9.0),

                validan("TC06", "Subota bez potvrde",
                        "Panorama", "2026-12-19", "15:00",
                        false, 10.0),

                validan("TC07", "Nedjelja bez potvrde",
                        "2D", "2026-12-20", "20:00",
                        false, 8.0),

                validan("TC08", "Posljednji petak prije 19:00",
                        "3D", "2026-12-25", "18:00",
                        false, 9.0),

                validan("TC09", "Student u petak prije 19:00",
                        "Panorama", "2026-12-25", "18:00",
                        true, 10.0),

// Studentski vikend

                validan("TC10", "Student 2D u subotu",
                        "2D", "2026-12-19", "15:00",
                        true, 7.0),

                validan("TC11", "Student 3D u subotu",
                        "3D", "2026-12-19", "20:00",
                        true, 7.0),

                validan("TC12", "Student Panorama u subotu",
                        "Panorama", "2026-12-19", "15:00",
                        true, 7.0),

                validan("TC13", "Student 2D u nedjelju",
                        "2D", "2026-12-20", "15:00",
                        true, 7.0),

                validan("TC14", "Student 3D u nedjelju",
                        "3D", "2026-12-20", "15:00",
                        true, 7.0),

                validan("TC15", "Student Panorama u nedjelju",
                        "Panorama", "2026-12-20", "20:00",
                        true, 7.0),

// Posljednji petak u mjesecu

                validan("TC16", "Akcijska cijena 2D",
                        "2D", "2026-12-25", "20:00",
                        false, 5.0),

                validan("TC17", "Akcijska cijena 3D",
                        "3D", "2026-12-25", "20:00",
                        false, 5.0),

                validan("TC18", "Akcijska cijena Panorama",
                        "Panorama", "2026-12-25", "20:00",
                        false, 5.0),

                validan("TC19", "Akcijska cijena 2D za studenta",
                        "2D", "2026-12-25", "20:00",
                        true, 5.0),

                validan("TC20", "Akcijska cijena 3D za studenta",
                        "3D", "2026-12-25", "20:00",
                        true, 5.0),

                validan("TC21", "Akcijska Panorama za studenta",
                        "Panorama", "2026-12-25", "20:00",
                        true, 5.0),

// Validne granične vrijednosti

                validan("TC34", "Donja granica vremena",
                        "2D", "2026-12-14", "12:00",
                        false, 8.0),
                validan("TC35", "Minut iznad donje granice",
                        "2D", "2026-12-14", "12:01",
                        false, 8.0),

                validan("TC36", "Minut ispod gornje granice",
                        "2D", "2026-12-14", "21:59",
                        false, 8.0),

                validan("TC37", "Gornja granica vremena",
                        "2D", "2026-12-14", "22:00",
                        false, 8.0),

                validan("TC39", "Minut prije pocetka akcije",
                        "2D", "2026-12-25", "18:59",
                        false, 8.0),

                validan("TC40", "Tacno na pocetku akcije",
                        "2D", "2026-12-25", "19:00",
                        false, 5.0),

                validan("TC41", "Minut nakon pocetka akcije",
                        "2D", "2026-12-25", "19:01",
                        false, 5.0),

                validan("TC42", "Student na donjoj granici",
                        "3D", "2026-12-19", "12:00",
                        true, 7.0),

                validan("TC43", "Student na gornjoj granici",
                        "Panorama", "2026-12-20", "22:00",
                        true, 7.0),

                validan("TC44", "Akcija petkom u 22:00",
                        "3D", "2026-12-25", "22:00",
                        false, 5.0),

// Kalendarske specificnosti

                validan("TC45", "Cetvrti petak nije posljednji",
                        "2D", "2026-10-23", "20:00",
                        false, 8.0),

                validan("TC46", "Peti petak je posljednji",
                        "2D", "2026-10-30", "20:00",
                        false, 5.0),

                validan("TC47", "Posljednji petak u februaru",
                        "3D", "2026-02-27", "20:00",
                        false, 5.0),

                validan("TC48", "Petak u prestupnoj godini",
                        "3D", "2024-02-23", "20:00",
                        false, 5.0),

                validan("TC49", "Petak posljednji dan mjeseca",
                        "Panorama", "2026-07-31", "20:00",
                        false, 5.0),

                validan("TC57", "Nanosekunda prije akcije",
                        "2D", "2026-12-25",
                        "18:59:59.999999999",
                        false, 8.0)
        );
    }

// ==========================================
// TESTOVI SA NEVALIDNIM ULAZNIM PARAMETRIMA
// ==========================================

    @ParameterizedTest(name = "{0} - {1}")
    @MethodSource("nevalidniTestniSlucajevi")
    void testNevalidnogObracunaCijene(
            String id,
            String opis,
            String vrstaProjekcije,
            LocalDate datum,
            LocalTime vrijeme,
            Boolean student) {

        assertThrows(
                IllegalArgumentException.class,
                () -> sistem.izracunajCijenu(
                        vrstaProjekcije,
                        datum,
                        vrijeme,
                        student
                ),
                id + ": " + opis
        );
    }

    static Stream<Arguments> nevalidniTestniSlucajevi() {
        return Stream.of(

                // Nevalidne vrste projekcija

                nevalidan("TC22", "Nepodrzana projekcija",
                        "4D", "2026-12-14", "15:00",
                        false),

                nevalidan("TC23", "Prazan string",
                        "", "2026-12-14", "15:00",
                        false),

                nevalidan("TC24", "Samo razmak",
                        " ", "2026-12-14", "15:00",
                        false),

                nevalidan("TC25", "Neodgovarajuca slova",
                        "panorama", "2026-12-14", "15:00",
                        false),

                nevalidan("TC26", "Dodatni razmaci",
                        " 2D ", "2026-12-14", "15:00",
                        false),

                nevalidan("TC27", "Nedostaje projekcija",
                        null, "2026-12-14", "15:00",
                        false),

                // Nevalidan datum
                nevalidan("TC28", "Nedostaje datum",
                        "2D", null, "15:00",
                        false),

// Nevalidno vrijeme

                nevalidan("TC29", "Vrijeme prije 12:00",
                        "2D", "2026-12-14", "10:00",
                        false),

                nevalidan("TC30", "Vrijeme nakon 22:00",
                        "2D", "2026-12-14", "23:00",
                        false),

                nevalidan("TC31", "Nedostaje vrijeme",
                        "2D", "2026-12-14", null,
                        false),

// Nevalidan studentski status

                nevalidan("TC32", "Nedostaje studentski status",
                        "2D", "2026-12-14", "15:00",
                        null),

// Nevalidne granicne vrijednosti

                nevalidan("TC33", "Minut ispod donje granice",
                        "2D", "2026-12-14", "11:59",
                        false),

                nevalidan("TC38", "Minut iznad gornje granice",
                        "2D", "2026-12-14", "22:01",
                        false),

// Validacija u kombinaciji sa pogodnostima

                nevalidan("TC50", "Nevalidna projekcija vikendom",
                        "4D", "2026-12-19", "15:00",
                        true),

                nevalidan("TC51", "Nevalidna projekcija petkom",
                        "4D", "2026-12-25", "20:00",
                        false),

                nevalidan("TC52", "Student prije radnog vremena",
                        "2D", "2026-12-19", "11:59",
                        true),

                nevalidan("TC53", "Akcija nakon dozvoljenog vremena",
                        "2D", "2026-12-25", "22:01",
                        false),

                nevalidan("TC54", "Nedostaje status tokom akcije",
                        "2D", "2026-12-25", "20:00",
                        null),

                // Granicne vrijednosti nanosekundne preciznosti

                nevalidan("TC55", "Nanosekunda ispod donje granice",
                        "2D", "2026-12-14",
                        "11:59:59.999999999",
                        false),

                nevalidan("TC56", "Nanosekunda iznad gornje granice",
                        "2D", "2026-12-14",
                        "22:00:00.000000001",
                        false)
        );
    }

// ==========================================
// POMOCNE METODE ZA KREIRANJE ARGUMENATA
// ==========================================

    private static Arguments validan(
            String id,
            String opis,
            String projekcija,
            String datum,
            String vrijeme,
            Boolean student,
            double ocekivanaCijena) {
        return Arguments.of(
                id,
                opis,
                projekcija,
                LocalDate.parse(datum),
                LocalTime.parse(vrijeme),
                student,
                ocekivanaCijena
        );
    }

    private static Arguments nevalidan(
            String id,
            String opis,
            String projekcija,
            String datum,
            String vrijeme,
            Boolean student) {

        return Arguments.of(
                id,
                opis,
                projekcija,
                datum == null
                        ? null
                        : LocalDate.parse(datum),
                vrijeme == null
                        ? null
                        : LocalTime.parse(vrijeme),
                student
        );
    }
}
