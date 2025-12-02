package org.example;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Liczba> liczby = List.of(
                new Liczba("1abc2"),
                new Liczba("pqr3stu8vwx"),
                new Liczba("a1b2c3d4e5f"),
                new Liczba("treb7uchet")
        );

        int suma = sumaLiczb(liczby);
        System.out.println("Suma wartości kalibracji: " + suma);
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