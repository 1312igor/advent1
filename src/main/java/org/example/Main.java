package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        try {
            List<String> linie = Files.readAllLines(Path.of("2023_1_input.txt"));

            List<Liczba> liczby = linie.stream()
                    .map(Liczba::new)
                    .collect(Collectors.toList());
            
            int suma = sumaLiczb(liczby);
            System.out.println("Suma wartości kalibracji: " + suma);

        } catch (IOException e) {
            System.err.println("Błąd odczytu pliku: " + e.getMessage());
        }
    }

    public static int sumaLiczb(List<Liczba> liczbaList) {
        int suma = 0;
        for (Liczba l : liczbaList) {
            int d = l.cyfraDziesiatek();
            int j = l.cyfraJednosci();
            suma += l.liczbaDwucyfrowa(d, j);
        }
        return suma;
    }
}