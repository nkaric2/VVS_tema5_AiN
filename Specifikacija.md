# Funkcionalna specifikacija – Sistem za kupovinu i rezervaciju kino ulaznica

## 1. Opis sistema

Sistem omogućava korisnicima odabir grada, filma i vrste projekcije, pregled dostupnih mjesta, kupovinu i rezervaciju kino ulaznica te obračun pojedinačne i ukupne cijene ulaznica.

Sistem je implementiran u programskom jeziku Java kao konzolna aplikacija, bez korištenja baze podataka.

## 2. Funkcionalnosti sistema

- Odabir grada i filma.
- Odabir datuma, vremena i vrste projekcije.
- Pregled slobodnih i zauzetih mjesta.
- Automatska dodjela susjednih slobodnih mjesta.
- Kupovina kino ulaznica.
- Rezervacija ulaznica bez prethodnog plaćanja.
- Plaćanje postojećih rezervacija.
- Oslobađanje mjesta nakon isteka neplaćene rezervacije.
- Obračun pojedinačne i ukupne cijene ulaznica.
- Primjena posebnih pogodnosti.

## 3. Poslovna pravila

### 3.1. Redovne cijene ulaznica

| Vrsta projekcije | Cijena |
|---|---:|
| 2D | 8 KM |
| 3D | 9 KM |
| Panorama | 10 KM |

### 3.2. Studentski vikend

Pogodnost vrijedi svake subote i nedjelje tokom cijelog radnog vremena kina, isključivo za korisnike sa važećom studentskom potvrdom.

Cijena ulaznice za sve vrste projekcija iznosi 7 KM, uz besplatne kokice.

### 3.3. Petak – izlazno veče

Pogodnost vrijedi svakog posljednjeg petka u mjesecu, za sve korisnike i sve vrste projekcija koje počinju u 19:00 ili kasnije.

Cijena pojedinačne ulaznice iznosi 5 KM.

### 3.4. Radno vrijeme

Radno vrijeme kina je od 12:00 do 00:00.

Dozvoljeno vrijeme početka projekcije je od 12:00 do 22:00, uključujući obje granične vrijednosti.
Prodaja ulaznica moguća je od 12:00 do 22:30, uključujući obje granične vrijednosti.

### 3.5. Kupovina ulaznica

Korisnik mora prihvatiti pravila obrade podataka prije kupovine ili rezervacije ulaznica.

Minimalan broj ulaznica po zahtjevu je jedna, a maksimalan pet.

Sva dodijeljena mjesta moraju biti slobodna, uzastopna i nalaziti se u istom redu.

Ukoliko nema dovoljnog broja odgovarajućih mjesta, zahtjev se odbija.

Ukupna cijena računa se kao proizvod broja ulaznica i pojedinačne cijene.

Kupovina ulaznica za projekciju koja je već započela nije dozvoljena.

### 3.6. Rezervacija ulaznica

Rezervacija bez prethodnog plaćanja moguća je više od pet sati prije početka projekcije.

Neplaćena rezervacija ističe tačno pet sati prije početka projekcije, nakon čega se rezervisana mjesta oslobađaju.

## 4. Funkcionalnost odabrana za istraživanje

Predmet sistematskog particioniranja ekvivalencije i AI testiranja jeste funkcionalnost obračuna pojedinačne cijene kino ulaznice.

### 4.1. Ulazni parametri

| Parametar | Tip podatka | Opis |
|---|---|---|
| vrstaProjekcije | String | Vrsta odabrane projekcije |
| datum | LocalDate | Datum održavanja projekcije |
| vrijeme | LocalTime | Vrijeme početka projekcije |
| student | Boolean | Informacija o posjedovanju važeće studentske potvrde |

### 4.2. Očekivano ponašanje

Sistem određuje pojedinačnu cijenu ulaznice na osnovu vrste projekcije, datuma, vremena početka projekcije i potvrđenog studentskog statusa.

Ukoliko korisnik ispunjava uslove za neku od posebnih pogodnosti, primjenjuje se odgovarajuća akcijska cijena. U suprotnom se primjenjuje redovna cijena odabrane vrste projekcije.

Pogodnosti se određuju prema datumu i vremenu projekcije, a ne prema trenutku kupovine ulaznice.

Dozvoljene oznake projekcija su 2D, 3D i Panorama.

Dozvoljeno vrijeme početka projekcije je od 12:00 do 22:00, uključujući obje granične vrijednosti.

Svi ulazni parametri su obavezni.

U slučaju nevalidnih ulaznih podataka, sistem odbija zahtjev za obračun cijene i prijavljuje grešku.

### 4.3. Izlazni podatak

Funkcionalnost vraća pojedinačnu cijenu ulaznice izraženu u konvertibilnim markama (KM), kao vrijednost tipa double.

U slučaju nevalidnog zahtjeva baca se izuzetak IllegalArgumentException.
