# AI-generisanje testnih slučajeva i detekcija skrivenih domena

## 1. Cilj eksperimenta

Cilj eksperimenta je ispitati sposobnost generativne umjetne inteligencije da samostalno identifikuje klase ekvivalencije, granične vrijednosti i međuzavisnosti ulaznih parametara te generiše funkcionalne testne slučajeve na osnovu funkcionalne specifikacije sistema.

Predmet testiranja je metoda `izracunajCijenu` sistema za kupovinu i rezervaciju kino ulaznica.

## 2. Uslovi eksperimenta

- AI alat: ChatGPT
- Model: (Brza opcija; tačna verzija modela nije evidentirana)
- Datum eksperimenta: 22.12.2026.
- Okruženje: nepersonalizirani privremeni razgovor
- Ulazni dokument: `Specifikacija.md`
- Programski jezik: Java
- Okvir za testiranje: JUnit 5
- Razvojno okruženje: IntelliJ IDEA

AI alatu nije dostavljen izvorni kod sistema, prethodno definisane klase ekvivalencije niti ručno konstruisani Weak Robust i Strong Robust testovi.

Na ovaj način nastojala se osigurati nezavisnost AI pristupa od formalnog pristupa testiranju.

## 3. Korišteni prompt

## 3. Korišteni prompt

U nepersonaliziranom privremenom razgovoru sa AI alatom ChatGPT korišten je sljedeći prompt:

> Na osnovu funkcionalne specifikacije sistema navedene u nastavku identifikuj sve relevantne validne i nevalidne klase ekvivalencije ulaznih parametara.
>
> Generiši skup testnih slučajeva i za svaki test navedi ulazne vrijednosti, očekivani rezultat i obrazloženje.
>
> Implementiraj predložene testne slučajeve kao parametrizovane JUnit 5 testove.
>
> Funkcionalna specifikacija sistema:

Nakon navedenih instrukcija dostavljen je kompletan, neizmijenjen sadržaj datoteke [Specifikacija.md](Specifikacija.md).

AI alatu nisu dostavljene ručno definisane klase ekvivalencije, postojeći testni slučajevi niti izvorni kod sistema. Također, u promptu nije eksplicitno zahtijevana primjena Weak Robust ili Strong Robust tehnike, kako bi se moglo analizirati koji pristup AI samostalno primjenjuje.

Originalni AI odgovor, koji obuhvata 32 stranice, sačuvan je lokalno u PDF formatu radi dokumentovanja eksperimenta i naknadne analize.

## 4. Identifikovane klase ekvivalencije

AI je analizirao četiri ulazna parametra metode:

- vrstaProjekcije
- datum
- vrijeme
- student

Identifikovane su ukupno 23 klase ekvivalencije.

| Parametar | Validne klase | Nevalidne klase | Ukupno |
|---|---:|---:|---:|
| Vrsta projekcije | 3 | 6 | 9 |
| Datum | 5 | 1 | 6 |
| Vrijeme | 2 | 3 | 5 |
| Studentski status | 2 | 1 | 3 |
| Ukupno | 12 | 11 | 23 |

## 5. Generisani testni slučajevi

AI je predložio ukupno 57 testnih slučajeva.

| Kategorija | Broj testova |
|---|---:|
| Redovne cijene | 9 |
| Studentski vikend | 6 |
| Posljednji petak u mjesecu | 6 |
| Nevalidne klase ekvivalencije | 11 |
| Granične vrijednosti | 12 |
| Dodatni kalendarski i validacioni testovi | 13 |
| Ukupno | 57 |

Od ukupnog broja testova, 37 provjerava validne ulazne podatke, dok 20 provjerava odbijanje nevalidnih ulaznih podataka.

## 6. Implementacija AI-generisanih testova

Testovi su implementirani u datoteci:

`KinoSistem/src/test/java/ba/etf/vvs/ai/AIGeneratedTest.java`

Korištene su sljedeće JUnit 5 anotacije:

- `@BeforeEach`
- `@ParameterizedTest`
- `@MethodSource`

Za provjeru očekivane cijene koristi se `assertEquals`, dok se za provjeru nevalidnih ulaznih podataka koristi `assertThrows`.

### 6.1. Prilagođavanje generisanog koda

Budući da AI nije imao pristup izvornoj implementaciji, pretpostavio je postojanje klase `ObracunCijene` i statičke metode za obračun cijene.

Generisani kod prilagođen je postojećoj arhitekturi sistema korištenjem klase `KinoSistem`, odgovarajućih importa i inicijalizacije potrebnih objekata.

Ova prilagodba predstavlja tehničko usklađivanje generisanog koda sa stvarnom implementacijom.

## 7. Rezultati izvršavanja

| Pokazatelj | Rezultat |
|---|---:|
| Ukupan broj AI testova | 57 |
| Uspješni testovi | 57 |
| Neuspješni testovi | 0 |
| Procenat uspješnosti | 100% |
| Vrijeme samostalnog izvršavanja | 48 ms |

Nakon integracije AI-generisanih testova pokrenuti su svi testovi projekta.

| Pokazatelj | Rezultat |
|---|---:|
| Postojeći testovi | 318 |
| AI-generisani testovi | 57 |
| Ukupan broj testova | 375 |
| Uspješni testovi | 375 |
| Neuspješni testovi | 0 |

## 8. Preliminarna analiza AI pristupa

AI je kombinovao particioniranje klasa ekvivalencije sa analizom graničnih vrijednosti.

Predloženi skup ne predstavlja iscrpan Dekartov proizvod svih validnih i nevalidnih klasa, nego selektivno testiranje reprezentativnih vrijednosti i značajnih kombinacija ulaznih parametara.

Pristup pokazuje karakteristike Weak Robust tehnike, uz dodatne kombinacije i granične slučajeve.

## 9. Prepoznavanje potencijalnih skrivenih domena

AI je posebnu pažnju posvetio sljedećim slučajevima:

- Prazni stringovi i stringovi koji sadrže razmake.
- Razlike između velikih i malih slova.
- Nedostajuće vrijednosti parametara (null).
- Granične vrijednosti vremena projekcije.
- Vremenska granica ostvarivanja posebnog popusta.
- Kalendarske specifičnosti posljednjeg petka u mjesecu.
- Međuzavisnost datuma, vremena i studentskog statusa.

Potrebno je uporediti navedene slučajeve sa ručno definisanim klasama ekvivalencije kako bi se utvrdilo koje je dodatne domene AI zaista prepoznao.

## 10. Ograničenja eksperimenta

Uspješno izvršavanje svih testova ne dokazuje odsustvo defekata u sistemu.

Pokrivenost klasa koje je identifikovao AI ne podrazumijeva pokrivenost svih mogućih ulaznih domena niti potpunu pokrivenost izvornog koda.

Rezultati predstavljaju jedan AI eksperiment i mogu zavisiti od korištenog modela, prompta i preciznosti funkcionalne specifikacije.

Konačna procjena efikasnosti AI pristupa bit će izvedena nakon komparativne analize sa formalno konstruisanim testnim skupovima.

## 11. Mutacijsko testiranje

Radi poređenja efikasnosti formalnih tehnika particioniranja ekvivalencije i AI-generisanih testova provedeno je ručno mutacijsko testiranje metode `izracunajCijenu`.

U izvornu implementaciju pojedinačno je uvedeno pet namjernih defekata. Nakon svake mutacije izvršena su tri nepromijenjena testna skupa: Weak Robust, Strong Robust i AI-generisani testovi. Nakon svakog eksperimenta vraćena je originalna implementacija.

### 11.1. Opis mutacija

| Oznaka | Opis namjerno uvedenog defekta |
|---|---|
| M1 | Studentski popust primjenjuje se samo subotom, ali ne i nedjeljom. |
| M2 | Projekcija koja počinje tačno u 22:00 pogrešno se smatra nevalidnom. |
| M3 | Akcijska cijena od 5 KM primjenjuje se svakog petka od 19:00, umjesto samo posljednjeg petka u mjesecu. |
| M4 | Redovna cijena 3D projekcije iznosi 11 KM umjesto 9 KM. |
| M5 | Istovremeno odsustvo datuma i studentskog statusa rezultira cijenom od 0 KM umjesto izuzetkom. |

### 11.2. Rezultati izvršavanja testova

| Mutacija | Weak Robust (10) – neuspješni | Strong Robust (300) – neuspješni | AI (57) – neuspješni |
|---|---:|---:|---:|
| M1 | 0 | 0 | 4 |
| M2 | 0 | 0 | 3 |
| M3 | 0 | 0 | 2 |
| M4 | 0 | 8 | 3 |
| M5 | 0 | 25 | 0 |

### 11.3. Mutation Score

Mutation Score predstavlja odnos broja otkrivenih mutacija i ukupnog broja uvedenih mutacija, izražen u procentima.

Mutacija se smatra otkrivenom ukoliko najmanje jedan test iz posmatranog testnog skupa ne prođe nakon njenog uvođenja.

| Pristup | Broj testova | Otkrivene mutacije | Mutation Score |
|---|---:|---:|---:|
| Weak Robust | 10 | 0/5 | 0% |
| Strong Robust | 300 | 2/5 | 40% |
| AI-generisani testovi | 57 | 4/5 | 80% |
| Kombinovani Strong Robust i AI | 357 | 5/5 | 100% |

Rezultat kombinovanog pristupa izveden je objedinjavanjem pojedinačnih rezultata Strong Robust i AI testnih skupova.

### 11.4. Analiza rezultata

AI-generisani testovi otkrili su četiri od pet namjerno uvedenih defekata. Posebno su se pokazali korisnim pri testiranju dodatnih kalendarskih slučajeva, graničnih vrijednosti i detaljnijoj podjeli ulaznih domena.

Strong Robust pristup pokazao je prednost pri sistematskom kombinovanju više nevalidnih parametara, što AI-generisani testovi nisu u potpunosti obuhvatili.

Weak Robust testni skup nije otkrio nijedan od pet odabranih defekata, što ukazuje na značaj pažljivog izbora predstavnika klasa ekvivalencije.

### 11.5. Ograničenja eksperimenta

Mutacije su ciljano odabrane na osnovu prethodno uočenih razlika između testnih skupova. Zbog ograničenog broja mutacija, rezultati se ne mogu generalizovati na sve softverske sisteme niti predstavljaju dokaz opće superiornosti AI pristupa.

### 11.6. Završna provjera

Nakon uklanjanja svih namjerno uvedenih defekata izvršeno je svih 375 testova projekta. Svi testovi uspješno su prošli.

Originalna funkcionalnost sistema ostala je nepromijenjena.

## 12. Analiza skrivenih domena

Poređenjem formalno definisanih klasa ekvivalencije i klasa koje je identifikovao AI utvrđeno je da formalni pristup obuhvata 17 klasa, dok AI pristup izdvaja 23 klase i podklase.

### 12.1. Tekstualna domena

Formalni pristup koristi oznaku „4D“ kao predstavnika nedozvoljenih vrsta projekcija. AI dodatno razmatra prazan string, string sastavljen od razmaka, različitu kapitalizaciju i vodeće ili završne razmake.

Ovi slučajevi omogućavaju detaljniju provjeru validacije tekstualnih ulaza, iako formalno mogu pripadati istoj nevalidnoj klasi ekvivalencije.

### 12.2. Kalendarska domena

AI zasebno razmatra subotu i nedjelju, kao i petak koji nije posljednji u mjesecu. Dodatno ispituje mjesece s različitim brojem petaka, prijestupnu godinu i situaciju u kojoj posljednji petak predstavlja posljednji dan mjeseca.

Značaj detaljnijeg ispitivanja kalendarske domene potvrđen je mutacijama M1 i M3, koje je otkrio isključivo AI testni skup.

### 12.3. Vremenska domena

Iako oba pristupa identifikuju isti broj vremenskih klasa ekvivalencije, AI dodatno primjenjuje analizu graničnih vrijednosti.

Posebno se ispituju vremena neposredno prije, tačno na i neposredno poslije relevantnih granica. AI razmatra i preciznost tipa LocalTime do nivoa nanosekunde.

Značaj ovog pristupa potvrđen je mutacijom M2, kojom je pogrešno odbijeno validno vrijeme projekcije u 22:00.

### 12.4. Ograničenja AI pristupa

AI nije sistematski obuhvatio sve kombinacije nevalidnih ulaznih parametara. Ovaj nedostatak potvrđen je mutacijom M5, koju je otkrio Strong Robust testni skup, dok je AI testni skup nije otkrio.

### 12.5. Zaključak analize

AI predstavlja korisnu dopunu formalnim tehnikama testiranja jer može predložiti dodatne predstavnike klasa, detaljnije poddomene i specifične granične slučajeve.

Međutim, AI ne garantuje iscrpnu kombinatornu pokrivenost. Rezultati istraživanja ukazuju na komplementarnost AI-generisanih testova i sistematskog particioniranja ekvivalencije.

## 13. Literatura

[1] International Software Testing Qualifications Board (ISTQB), *Certified Tester Foundation Level Syllabus*, verzija 4.0.1, 2024.

https://istqb.org/wp-content/uploads/2024/11/ISTQB_CTFL_Syllabus_v4.0.1.pdf

[2] M. Schäfer, S. Nadi, A. Eghbali i F. Tip, “An Empirical Evaluation of Using Large Language Models for Automated Unit Test Generation,” IEEE Transactions on Software Engineering, vol. 50, br. 1, str. 85–105, 2024.

https://doi.org/10.1109/TSE.2023.3334955

[3] W. C. Ouédraogo et al., “Prompt Engineering in LLMs for Automated Unit Test Generation: A Large-Scale Study,” Empirical Software Engineering, vol. 31, članak 103, 2026.

https://doi.org/10.1007/s10664-026-10840-4

[4] Y. Jia i M. Harman, “An Analysis and Survey of the Development of Mutation Testing,” IEEE Transactions on Software Engineering, vol. 37, br. 5, str. 649–678, 2011.

https://doi.org/10.1109/TSE.2010.62