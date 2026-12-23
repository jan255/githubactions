<!--
Sync Impact Report (usunąć przed commitem)
- Wersja: szablon bez wersji → 1.0.0 (pierwsze przyjęcie)
- Zmienione zasady: brak (wszystkie nowe)
- Dodane sekcje: Core Principles I–V, Ograniczenia techniczne, Przebieg pracy, Governance
- Usunięte sekcje: brak
- Odłożone TODO: brak
- Do wiadomości:
  - pom.xml ustala wersję Javy (21), ale nie ustala wersji Mavena.
  - CI uruchamia `mvn package -DskipTests` i `mvn test`, a nie `mvn verify`.
-->

# actions-demo Constitution

## Core Principles

### I. Najpierw test, potem kod (NIENARUSZALNA)

- Każda zmiana zachowania kodu produkcyjnego MUSI zaczynać się od testu.
- Test MUSI zostać uruchomiony i nie przejść z oczekiwanego powodu, zanim powstanie kod.
- Naprawa błędu MUSI zaczynać się od testu, który ten błąd odtwarza.

Uzasadnienie: test, który najpierw nie przeszedł, dowodzi, że sprawdza nowe zachowanie.

### II. JUnit 5 i AssertJ

- Testy MUSZĄ być pisane w JUnit 5 (Jupiter).
- Asercje MUSZĄ używać AssertJ; asercje JUnit (`Assertions.*`) są niedozwolone.

Uzasadnienie: jeden styl testów ułatwia ich czytanie i daje czytelne komunikaty o błędach.

### III. Skończone znaczy: `mvn verify` przechodzi

- Zadanie jest skończone dopiero wtedy, gdy `mvn verify` na całym projekcie kończy się sukcesem.
- Testów NIE WOLNO pomijać, wyłączać ani usuwać po to, żeby build przeszedł.

Uzasadnienie: jedno polecenie daje jednoznaczną odpowiedź, czy praca jest gotowa.

### IV. Bez nowych zależności bez zgody

- Dodanie zależności lub wtyczki do `pom.xml` WYMAGA wcześniejszej, wyraźnej zgody właściciela
  projektu.
- Prośba o zgodę MUSI podawać nazwę, wersję, zakres (scope) i powód.
- Bez zgody należy użyć biblioteki standardowej Javy albo zależności już obecnych w `pom.xml`.

Uzasadnienie: każda zależność to koszt utrzymania i ryzyko, o których decyduje właściciel.

### V. Małe zadania

- Jedno zadanie MUSI obejmować jedno zachowanie, które da się sprawdzić testem.
- Zadanie, które obejmuje kilka niezależnych zachowań, MUSI zostać podzielone.
- Po każdym zadaniu projekt MUSI spełniać zasadę III.

Uzasadnienie: małą zmianę łatwiej sprawdzić, zrozumieć i wycofać.

## Ograniczenia techniczne

- Źródłem prawdy o wersjach Javy, Mavena, zależności i wtyczek jest `pom.xml`. Innych wersji
  NIE WOLNO zakładać ani zmieniać bez zgody właściciela.
- Projekt budowany jest wyłącznie Mavenem.
- Springa (w tym Spring Boot i pozostałych modułów) NIE WOLNO używać.
- Komunikaty błędów, w tym treści wyjątków tworzonych w kodzie projektu, MUSZĄ być po polsku.

## Przebieg pracy

1. Wybierz jedno małe zadanie (zasada V).
2. Napisz test i potwierdź, że nie przechodzi (zasady I i II).
3. Napisz najmniejszy kod, z którym test przechodzi.
4. Uporządkuj kod, utrzymując przechodzące testy.
5. Uruchom `mvn verify`; dopiero po sukcesie oznacz zadanie jako skończone (zasada III).

## Governance

- Konstytucja ma pierwszeństwo przed innymi praktykami i dokumentami w projekcie.
- Zmiana konstytucji WYMAGA zgody właściciela projektu, podania powodu oraz aktualizacji wersji
  i daty.
- Wersjonowanie: MAJOR – usunięcie zasady lub zmiana jej sensu; MINOR – nowa zasada, sekcja lub
  istotne rozszerzenie; PATCH – doprecyzowanie bez zmiany znaczenia.
- Zgodność z konstytucją MUSI być sprawdzona w każdym planie (`/speckit-plan`) i przy przeglądzie
  każdej zmiany. Odstępstwo WYMAGA zgody właściciela i zapisania powodu w planie.

**Version**: 1.0.0 | **Ratified**: 2026-12-23 | **Last Amended**: 2026-12-23
