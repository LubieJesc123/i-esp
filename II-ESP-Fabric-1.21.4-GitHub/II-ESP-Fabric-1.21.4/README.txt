II ESP — Minecraft Java 1.21.4 (Fabric)

Co robi:
- złota siekiera w głównej ręce: czerwony kontur gracza
- łuk w głównej ręce: zielony kontur gracza
- działa po stronie klienta; nie wymaga pluginu na serwerze

Jak uzyskać plik JAR:
1. Zaloguj się na github.com i utwórz nowe repozytorium (np. ii-esp).
2. Wgraj do repozytorium CAŁĄ zawartość tej paczki, zachowując foldery.
3. Otwórz zakładkę Actions i wybierz "Build II ESP".
4. Jeśli workflow nie uruchomił się automatycznie, kliknij Run workflow.
5. Po zakończeniu otwórz wykonany workflow i pobierz artifact
   "II-ESP-Minecraft-1.21.4".
6. Wypakuj pobrany artifact ZIP. Plik .jar skopiuj do .minecraft/mods.

Wymagania:
- Minecraft Java Edition 1.21.4
- Fabric Loader
- Fabric API 1.21.4
- Java 21

Uwaga:
To jest projekt źródłowy z automatycznym budowaniem. JAR nie jest dołączony,
ponieważ kompilacja odbywa się na GitHubie. Testuj na serwerach, na których
takie modyfikacje są dozwolone. Niektóre serwery mogą ograniczać ESP.
