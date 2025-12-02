package org.example;

public class Liczba {
    private String slowo;

    public Liczba(String slowo) {
        this.slowo = slowo;
    }

    public int cyfraDziesiatek() {
        for (char c : slowo.toCharArray()) {
            if (Character.isDigit(c)) {
                return Character.getNumericValue(c);
            }
    } return 0;}

    public int cyfraJednosci() {
        for (int i = slowo.length() - 1; i >= 0; i--) {
            char c = slowo.charAt(i);
            if (Character.isDigit(c)) {
                return Character.getNumericValue(c);
            }
        }
        return 0;
    }

    public int liczbaDwucyfrowa(int d, int j) {
        return d * 10 + j;
    }
}
