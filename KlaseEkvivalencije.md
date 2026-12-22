## Odabir metode testiranja i definisanje klasa ekvivalencije

Metoda koju smo odlučili testirati, zajedno sa parametrima:
izracunajCijenu(
    String vrstaProjekcije,
    LocalDate datum,
    LocalTime vrijeme,
    Boolean student
)

Krenut ćemo od prvog parametra, to je vrstaProjekcije.
U poslovnim pravilima smo naveli da naš sistem može imati 3 vrste projekcije:
- 2D, koji košta 8KM;
- 3D, koji košta 9KM;
- Panorama, koja košta 10KM
Nevalidna stanja su sve ostale oznake pored 2D, 3D i Panorame.
Ovaj parametar je obavezan.

Na osnovu datih informacija formirajmo sljedeće klase:
- P1: Vrijednost: 2D,  Validnost: validna, Izabrani predstavnik: "2D";
- P2: Vrijednost: 3D,  Validnost: validna, Izabrani predstavnik: "3D";
- P3: Vrijednost: Panorama,  Validnost: validna, Izabrani predstavnik: "Panorama";
- P4: Vrijednost: ostale naznake,  Validnost: nevalidna, Izabrani predstavnik: "4D";
- P5: Vrijednost: odsustvo vrijednosti,  Validnost: nevalidna, Izabrani predstavnik: null.

S ovime imamo 3 validne i 2 navelidne klase.
Odabrali smo 3 validne, jer svaka projekcija može imati različite cijene.

Sljedeći parametar je datum projekcije, gdje imamo definisane sljedeće klase:
- D1: Opis: subota ili nedjelja, Validnost: validna, Izabrani predstavnik: "26.12.2026.";
- D2: Opis: posljednji petak u mjesecu, Validnost: validna, Izabrani predstavnik: "25.12.2026.";
- D3: Opis: ostali dani, Validnost: validna, Izabrani predstavnik: "28.12.2026.";
- D4: Opis: odsustvo vrijednosti, Validnost: nevalidna, Izabrani predstavnik: null;

Imamo 3 validne i 1 nevalidnu klasu.

Parametar kojeg sada obrađujemo je vrijeme.
Vremena spomenuta unutar našeg sistema:
- 12:00 - otvaranje kina;
- 19:00 - početak akcije posljednjeg petka u mjesecu:
- 22:00 - najkasniji dozvoljeni početak projekcije filma;
- 22:30 - završetak prodaje ulaznica;
- 00:00 - zatvaranje kina.

Budući da izabrana metoda računa cijenu ulaznice na osnovu vremena početka projekcije, završetak prodaje ulaznica u 22:30 i zatvaranje kina u 00:00 ne predstavljaju posebne granice pri testiranju ove metode.

Definisane klase za testiranje parametra:
- V1: Raspon vrijednosti: prije 12:00, Validnost: nevalidna, Izabrani predstavnik: "10:00";
- V2: Raspon vrijednosti: od 12:00 do prije 19:00, Validnost: validna, Izabrani predstavnik: "15:00";
- V3: Raspon vrijednosti: Od 19:00 do uključivo 22:00, Validnost: validna, Izabrani predstavnik: "20:00" ;
- V4: Raspon vrijednosti: poslije 22:00, Validnost: nevalidna, Izabrani predstavnik: "23:00";
- V5: Raspon vrijednosti: odsustvo vrijednosti, Validnost: nevalidna, Izabrani predstavnik: null.

Ovime imamo 2 validne i 3 nevalidne klase. Odabrali smo dvije validne klase jer se posljednjeg petka u mjesecu cijena ulaznice mijenja u 19:00, iako su vremena prije i poslije 19:00 unutar dozvoljenog intervala.

Zadnji parametar je student, te imamo sljedeće definisane klase:
- S1: Opis: korisnik ima studentsku potvrdu, Validnost: validna, Izabrani predstavnik: true;
- S2: Opis: korisnik nema studentsku potvrdu, Validnost: validna, Izabrani predstavnik: false;
- S3: Opis: odsustvo vrijednosti, Validnost: nevalidna, Izabrani predstavnik: null.

Ovime smo obuhvatili i definisali sve klase ekvivalenticije parametara izabrane metode.



