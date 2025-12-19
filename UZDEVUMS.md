# Praktiskais uzdevums - Java klases un konstruktori

## Mērķis
Izveidot klasi `Telefons` ar konstruktoriem un metodēm, lai praktizētu objektu orientētās programmēšanas pamatus.

## Uzdevums

### 1. Izveidojiet klasi `Telefons.java`

Klasē jābūt šādiem laukiem:
- `String razotajs` (piemēram, "Samsung", "Apple", "Xiaomi")
- `String modelis` (piemēram, "Galaxy S23", "iPhone 15")
- `double ekranaIzmers` (collās, piemēram, 6.5)
- `int baterijas_kapacitate` (mAh, piemēram, 4500)
- `String krasa` (piemēram, "melns", "balts")

### 2. Izveidojiet 3 konstruktorus:

1. **Bezparametru konstruktors** - nekas nav jāinicializē
2. **Konstruktors ar vienu parametru** - `razotajs`
3. **Konstruktors ar visiem parametriem** - visi 5 lauki

### 3. Izveidojiet metodes:

1. **`void zvanitNumeram(String numurs)`**
   - Izdrukā: "Zvana uz numuru: [numurs]"

2. **`String uzladesBateriju(int procenti)`**
   - Aprēķina jauno baterijas līmeni
   - Atgriež: "Baterija uzlādēta līdz [procenti]%"

3. **`void instaletLietotni(String lietotnesNosaukums)`**
   - Izdrukā: "Instalē lietotni: [lietotnesNosaukums]"

4. **`String nofotografet(String objekts)`**
   - Atgriež: "Nofotografēts: [objekts] ar [modelis]"


## Papilduzdevumi (izvēles):

1. Pievienojiet metodi `void parsledzasRezims(String rezims)`, kas pārslēdz telefonu uz dažādiem režīmiem (kluss, vibrācija, normāls)
2. Pievienojiet metodi `boolean irPietiekamaBaterija(int minimalaisProcents)`, kas pārbauda, vai baterija ir virs minimālā līmeņa
3. Izveidojiet konstruktoru ar 3 parametriem: razotajs, modelis, krasa

## Vērtēšanas kritēriji:

- ✓ Klase `Telefons` izveidota ar visiem laukiem
- ✓ Visi 3 konstruktori darbojas pareizi
- ✓ Visas 4 metodes implementētas
- ✓ Kods ir sakārtots un lasāms
- ✓ Konsoles izvade ir skaidra un saprotama


Pārliecinieties, ka programma kompilējas un darbojas bez kļūdām!
