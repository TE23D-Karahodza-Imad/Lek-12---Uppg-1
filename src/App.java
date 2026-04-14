import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.lang.reflect.Type;
import java.util.*;

public class App {

    public static void main(String[] args) throws Exception {

        Gson gson = new Gson();
        Type personListType = new TypeToken<List<Person>>() {}.getType();

        // Läs in alla JSON-filer
        List<Person> medlemmar   = läsFil("medlemmar.json",   gson, personListType);
        List<Person> fHjälpen    = läsFil("f_hjälpen.json",   gson, personListType);
        List<Person> avstängda   = läsFil("avstängda.json",   gson, personListType);
        List<Person> besökande   = läsFil("besökande.json",   gson, personListType);

        System.out.println("=== Lek 12: Uppg 1 – Sportevenemang ===\n");

        // -------------------------------------------------------
        // Del A: Hitta medlemmar som också har Första Hjälpen
        // -------------------------------------------------------
        Set<Person> säkerhetsAnsvariga = new HashSet<>(medlemmar);
        säkerhetsAnsvariga.retainAll(new HashSet<>(fHjälpen)); // Snitt (intersection)

        System.out.println("--- Del A: Säkerhetsansvariga ---");
        System.out.println("Antal medlemmar med Första Hjälpen-utbildning: " + säkerhetsAnsvariga.size());

        // Spara till fil
        sparaFil("medlemmar_f_hjälp.json", new ArrayList<>(säkerhetsAnsvariga), gson);
        System.out.println("Sparad till: medlemmar_f_hjälp.json\n");

        // -------------------------------------------------------
        // Del B: Skapa deltagarlistan (besökande + medlemmar) - avstängda
        // -------------------------------------------------------
        Set<Person> deltagare = new HashSet<>(besökande); // Börja med besökande
        deltagare.addAll(new HashSet<>(medlemmar));       // Union: lägg till lokala medlemmar
        deltagare.removeAll(new HashSet<>(avstängda));    // Differens: ta bort avstängda

        System.out.println("--- Del B: Deltagarlista ---");
        System.out.println("Antal idrottare som ska delta: " + deltagare.size());

        // Spara till fil
        sparaFil("deltagare.json", new ArrayList<>(deltagare), gson);
        System.out.println("Sparad till: deltagare.json");
    }

    // Hjälpmetod: Läser en JSON-fil och returnerar en lista av Person-objekt
    private static List<Person> läsFil(String filnamn, Gson gson, Type type) throws IOException {
        try (Reader reader = new FileReader(filnamn)) {
            List<Person> lista = gson.fromJson(reader, type);
            System.out.println("Läste " + lista.size() + " poster från: " + filnamn);
            return lista;
        }
    }

    // Hjälpmetod: Sparar en lista av Person-objekt till en JSON-fil
    private static void sparaFil(String filnamn, List<Person> lista, Gson gson) throws IOException {
        try (Writer writer = new FileWriter(filnamn)) {
            gson.toJson(lista, writer);
        }
    }
}
