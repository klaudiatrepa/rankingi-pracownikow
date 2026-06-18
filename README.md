# Reporter – ranking pracowników

Program wczytuje arkusze godzinowe pracowników z plików `.xls` i wyświetla trzy rankingi:
- pracownicy według łącznej liczby przepracowanych godzin
- miesiące według łącznej liczby przepracowanych godzin
- 10 najbardziej pracowitych dni

## Uruchomienie

**Krok 1.** Pobierz plik `reporter-1.0-jar-with-dependencies.jar` z [folderu release](release/reporter-1.0-jar-with-dependencies.jar).

**Krok 2.** Otwórz Terminal i przejdź do folderu, w którym zapisałeś/aś pobrany plik, np.:

```bash
cd ~/Downloads
```

**Krok 3.** Uruchom program:

```bash
java -jar reporter-1.0-jar-with-dependencies.jar
```

**Krok 4.** Program zapyta o ścieżkę do katalogu z danymi. Wpisz ścieżkę do folderu z plikami `.xls`, np.:

```
Podaj ścieżkę do katalogu z danymi: /Users/klaudia/Desktop/reporter-dane
```
![wykonany_program](image.png)

## Struktura katalogów z danymi

Program oczekuje następującej struktury — pliki `.xls` pogrupowane według roku i miesiąca:

```
reporter-dane/
├── 2012/
│   ├── 01/
│   │   ├── Kowalski_Jan.xls
│   │   └── Nowak_Piotr.xls
│   └── 02/
│       └── Kowalski_Jan.xls
```

Nazwa pliku musi mieć format `Nazwisko_Imie.xls`.

## Kod źródłowy

```
src/main/java/reporter/
├── Main.java            – uruchomienie programu, obsługa wejścia z konsoli
├── DataLoader.java      – wyszukiwanie plików .xls i wczytywanie danych
├── RankingData.java     – przechowywanie zebranych danych
└── RankingPrinter.java  – wyświetlanie rankingów
```