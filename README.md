# Lek 12 – Uppg 1: Sportevenemang (JSON + Mängdlära)

## Vad programmet gör

Läser in fyra JSON-filer och utför mängdoperationer:

- **Del A**: Hittar medlemmar som OCKSÅ finns i f_hjälpen-listan (snitt / intersection).
  Resultatet sparas till `medlemmar_f_hjälp.json`.

- **Del B**: Skapar deltagarlistan = (besökande ∪ medlemmar) − avstängda.
  Resultatet sparas till `deltagare.json`.

## Viktigt – Gson-biblioteket krävs!

Innan du kan köra koden måste du lägga till Gson JAR-filen i `lib/`-mappen.

1. Ladda ner `gson-2.10.1.jar` från:
   https://repo1.maven.org/maven2/com/google/code/gson/gson/2.10.1/gson-2.10.1.jar

2. Placera den nedladdade filen i: `lib/gson-2.10.1.jar`

3. Kör sedan programmet från `Lek 12 - Uppg 1/`-mappen (VS Code hanterar classpath automatiskt).

## Filer

| Fil | Innehåll |
|---|---|
| `src/App.java` | Huvudprogram |
| `src/Person.java` | Personklass med equals/hashCode |
| `medlemmar.json` | Klubbens egna medlemmar |
| `f_hjälpen.json` | Personer med Första Hjälpen-utbildning |
| `besökande.json` | Externa besökare till evenemanget |
| `avstängda.json` | Avstängda idrottare |
