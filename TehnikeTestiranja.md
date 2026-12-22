
# Tehnike testiranja

Nakon definisanja klasa ekvivalencije za sva četiri parametra metode `izracunajCijenu()`, potrebno je odrediti na koji način ćemo kombinovati predstavnike klasa i formirati testne slučajeve.

Koristit ćemo četiri tehnike testiranja:
- Weak Normal (WN);
- Strong Normal (SN);
- Weak Robust (WR);
- Strong Robust (SR).

Pregled prethodno definisanih klasa ekvivalencije:

| Parametar | Validne klase | Nevalidne klase | Ukupno |
|---|---:|---:|---:|
| vrstaProjekcije | 3 | 2 | 5 |
| datum | 3 | 1 | 4 |
| vrijeme | 2 | 3 | 5 |
| student | 2 | 1 | 3 |
| Ukupno | 10 | 7 | 17 |

## 1. Weak Normal (WN)

Kod ove tehnike koristimo isključivo validne klase ekvivalencije. Cilj je da svaka validna klasa svakog parametra bude zastupljena barem jednom, uz minimalan broj testnih slučajeva.

Broj potrebnih testnih slučajeva određujemo tako što uzimamo najveći broj validnih klasa među parametrima.

WN = max(3, 3, 2, 2) = 3

Primjer testnih slučajeva:

| Test | Projekcija | Datum | Vrijeme | Student | Očekivani rezultat |
|---|---|---|---|---|---|
| WN1 | 2D | 28.12.2026. | 15:00 | false | 8 KM |
| WN2 | 3D | 26.12.2026. | 15:00 | true | 7 KM |
| WN3 | Panorama | 25.12.2026. | 20:00 | false | 5 KM |

Ovime smo obuhvatili sve validne klase, ali nismo testirali sve njihove međusobne kombinacije.

Naprimjer, ukoliko postoji greška prilikom obračuna studentskog popusta za Panorama projekciju, navedeni testovi je neće otkriti.

## 2. Strong Normal (SN)

Kod ove tehnike također koristimo isključivo validne klase, ali za razliku od Weak Normal tehnike, testiramo sve moguće međusobne kombinacije predstavnika validnih klasa.

Broj testnih slučajeva dobijamo računanjem Kartezijevog proizvoda validnih klasa.

SN = 3 × 3 × 2 × 2 = 36

Primjeri nekih od testnih slučajeva:

| Test | Projekcija | Datum | Vrijeme | Student | Očekivani rezultat |
|---|---|---|---|---|---|
| SN1 | 2D | 26.12.2026. | 15:00 | true | 7 KM |
| SN2 | 2D | 26.12.2026. | 15:00 | false | 8 KM |
| SN3 | 2D | 26.12.2026. | 20:00 | true | 7 KM |
| SN4 | 2D | 26.12.2026. | 20:00 | false | 8 KM |
| SN5 | Panorama | 26.12.2026. | 15:00 | true | 7 KM |

Na isti način formiramo i preostale kombinacije.

Prednost ove tehnike jeste mogućnost otkrivanja grešaka koje nastaju usljed međusobne zavisnosti validnih parametara. Nedostatak je veći broj testnih slučajeva u odnosu na Weak Normal tehniku.

## 3. Weak Robust (WR)

Kod ove tehnike testiramo i validne i nevalidne klase ekvivalencije.

Prvo formiramo testne slučajeve kao kod Weak Normal tehnike, čime obuhvatamo sve validne klase.

Zatim za svaku nevalidnu klasu formiramo poseban testni slučaj, tako da samo jedan parametar ima nevalidnu vrijednost, dok ostali parametri imaju validne vrijednosti.

Broj testnih slučajeva dobijamo sabiranjem broja Weak Normal testova i ukupnog broja nevalidnih klasa.

WR = max(3, 3, 2, 2) + (2 + 1 + 3 + 1)

WR = 3 + 7 = 10

Tabela svih Weak Robust testnih slučajeva:

| Test | Projekcija | Datum | Vrijeme | Student | Očekivani rezultat |
|---|---|---|---|---|---|
| WR1 | 2D | 28.12.2026. | 15:00 | false | 8 KM |
| WR2 | 3D | 26.12.2026. | 15:00 | true | 7 KM |
| WR3 | Panorama | 25.12.2026. | 20:00 | false | 5 KM |
| WR4 | 4D | 28.12.2026. | 15:00 | false | Izuzetak |
| WR5 | null | 28.12.2026. | 15:00 | false | Izuzetak |
| WR6 | 2D | null | 15:00 | false | Izuzetak |
| WR7 | 2D | 28.12.2026. | 10:00 | false | Izuzetak |
| WR8 | 2D | 28.12.2026. | 23:00 | false | Izuzetak |
| WR9 | 2D | 28.12.2026. | null | false | Izuzetak |
| WR10 | 2D | 28.12.2026. | 15:00 | null | Izuzetak |

Kod nevalidnih ulaznih podataka očekujemo izuzetak tipa `IllegalArgumentException`.

Ovom tehnikom provjeravamo ponašanje sistema kada je pojedinačni parametar nevalidan. Međutim, ne provjeravamo situacije u kojima je više parametara istovremeno nevalidno.

## 4. Strong Robust (SR)

Kod ove tehnike testiramo sve moguće kombinacije predstavnika validnih i nevalidnih klasa ekvivalencije.

Za razliku od Weak Robust tehnike, ovdje možemo imati više nevalidnih parametara unutar jednog testnog slučaja.

Broj testnih slučajeva dobijamo računanjem Kartezijevog proizvoda svih klasa.

SR = (3 + 2) × (3 + 1) × (2 + 3) × (2 + 1)

SR = 5 × 4 × 5 × 3 = 300

Od ukupno 300 testnih slučajeva:
- 36 testnih slučajeva sadrži isključivo validne parametre;
- 264 testna slučaja sadrže barem jedan nevalidan parametar.

Primjeri nekih od testnih slučajeva:

| Test | Projekcija | Datum | Vrijeme | Student | Očekivani rezultat |
|---|---|---|---|---|---|
| SR1 | 2D | 26.12.2026. | 15:00 | true | 7 KM |
| SR2 | 4D | 26.12.2026. | 15:00 | true | Izuzetak |
| SR3 | 4D | null | 15:00 | true | Izuzetak |
| SR4 | 4D | null | 23:00 | true | Izuzetak |
| SR5 | null | null | null | null | Izuzetak |

Preostale kombinacije generisat ćemo programski prilikom implementacije parametrizovanih testova.

Prednost ove tehnike jeste potpuna pokrivenost kombinacija definisanih klasa ekvivalencije. Nedostatak je veliki broj testnih slučajeva, koji raste povećanjem broja parametara i njihovih klasa.

## 5. Poređenje teorijskog broja testnih slučajeva

| Tehnika | Broj testnih slučajeva |
|---|---:|
| Weak Normal | 3 |
| Strong Normal | 36 |
| Weak Robust | 10 |
| Strong Robust | 300 |

U praktičnom dijelu istraživanja implementirat ćemo Weak Robust i Strong Robust testne slučajeve koristeći parametrizovane JUnit testove.

Dobijene rezultate uporedit ćemo s rezultatima testnih slučajeva koje generiše AI na osnovu funkcionalne specifikacije sistema.
