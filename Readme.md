# Trekkrutine for beregning av forskuddstrekk

Disse java-klassene beregner tabelltrekk for inntektsåret 2027.

Det er metoden `beregnTabelltrekk` i klassen `Trekkrutine` som skal kalles når tabelltrekket skal beregnes.

Ønsker man hele tabellen kalles metoden `beregnHeleTabellen`. Denne returnerer et objekt med alle trekkgrunnlag/trekk, samt den overskytende prosenten som hører til den aktuelle tabellen.

### Årlige endringer
Endringene i skattesatsene for 2027 er lagt inn i klassen `Konstanter`.

Pakkenavnet er endret til 2027 i alle klassene.

ArtifactId i pom-filen er også endret fra 2026 til 2027.

### Endringer for brukere som inkluderer trekkrutinen i egen kodebase
For brukere som inkluderer trekkrutinen i egen kodebase, så burde trekkrutinen funksjonelt fungere likt som for tidligere inntektsår.
Dvs metode beregnTrekk. For "beregnHeleTabellen" så er det syntaksendringer.
Java versjon er endret til 25, men koden er fortsatt kompatibel med java 17.

### Endringer for brukere som bruker trekkrutinen som en referanseimplementasjon

Internlogikken har blitt justert til å være tilpasset gjennomsnittlig lønnsmottaker.
Det vil si lønnsmottaker med 5 ukers ferie, 12% feriepenger og trekk i lønn for ferie.
Det antas noe høyere andel trekkfri inntekt enn tidligere. 'Antatt årslønn' blir omlag 0.2% høyere.
For spesielt interesserte så er det en kommentar i Trekkrutine som forklarer beregningen

Det er større endringer på dagstabellene. Disse var tidligere ikke konsistente sett mot de andre tabellene.

#### Endringer Konstanter
Prosentsatser er nå i desimaltall. ( 22% er 0.22 istedenfor 22.0). Det gjør
skatteberegningskoden enklere. Det er ikke lenger behov for satsene LAV_GRENSE_TRYGDEAVGIFT og HOY_GRENSE_TRYGDEAVGIFT,
siden skatteberegningskoden er forenklet. De er derfor fjernet.

Satsene FELLES_SKATT_VANLIG, FELLES_SKATT_FINNMARK og SKATTORE er erstattet av:
SKATT_ALMINNELIG_INNTEKT_VANLIG
SKATT_ALMINNELIG_INNTEKT_TILTAKSSONE

En rekke satser hadde tidligere verdien 0 og var rester av gammelt regelverk. Disse er fjernet fra Konstanter.


#### Periodefaktorer
Periodefaktorer som tidligere var en del av enum Periode, blir nå regnet ut av trekkrutinen der de brukes.
Disse blir rundet av til 3 desimaler for implementasjoner skal kunne benytte tabeller for disse faktorene
istedenfor å porte beregningen av disse faktorene.
Periodefaktorene kan skrives ut av 'SkrivUtPeriodefaktorer' hvis det er behov for disse:

Faktorene er likevel dokumentert her.

##### Normaltabeller 8000-8400, 9010-9400
| Periode  | tilAarsloennFaktor | trekkperiode |
|----------|--------------------|--------------|
| 1_MAANED | 12.144             | 10.5         |
| 14_DAGER | 26.312             | 22.75        |
| 1_UKE    | 52.624             | 45.5         |
| 4_DAGER  | 65.78              | 56.875       |
| 3_DAGER  | 87.707             | 75.833       |
| 2_DAGER  | 131.56             | 113.75       |
| 1_DAG    | 263.12             | 227.5        |

##### Spesialtabeller 12 måneders trekk 7350, 7500, 7700, 6350, 6500, 6700, 0100, 0101, 7150, 7160
| Periode  | tilAarsloennFaktor | trekkperiode |
|----------|--------------------|--------------|
| 1_MAANED | 12                 | 12           |
| 14_DAGER | 26                 | 26           |
| 1_UKE    | 52                 | 52           |
| 4_DAGER  | 65                 | 65           |
| 3_DAGER  | 86.667             | 86.667       |
| 2_DAGER  | 130                | 130          |
| 1_DAG    | 260                | 260          |


##### Spesialtabeller 10.5 måneders trekk 7300, 7550, 6300, 6550, 7170

| Periode  | tilAarsloennFaktor | trekkperiode |
|----------|--------------------|--------------|
| 1_MAANED | 12                 | 10.5         |
| 14_DAGER | 26                 | 22.75        |
| 1_UKE    | 52                 | 45.5         |
| 4_DAGER  | 65                 | 56.875       |
| 3_DAGER  | 86.667             | 75.833       |
| 2_DAGER  | 130                | 113.75       |
| 1_DAG    | 260                | 227.5        |


### Fjerne bruk av overskytende prosent
Trekkrutinen har tidligere (før 2025) beregnet forskuddstrekket etter vanlige skatteregler opp til en viss grense. Etter denne grensen benyttet man en angitt prosent. For månedstabeller var denne grensen 99800.
Dette ga unøyaktig trekk over denne grensen. Fra og med 2025 så beregner trekkrutinen trekket på vanlig måte også over denne grensen.
For de som likevel av en eller annen grunn ønsker en overskytende prosent så har vi laget en metode som beregner en omtrentlig overskytende prosent for en tabell `finnOverskytendeProsentForTabell`.  
Denne bør uansett ikke benyttes på beløp som tilsvarer en årsinntekt lavere enn det høyeste trinnet på trinnskatten, for 2027 1 525 900.

