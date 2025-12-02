import org.example.Liczba;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class LiczbaTest {
    @Test
    public void zwrociPierwszaCyfreZLewej1(){
        Liczba liczba = new Liczba("1abc2");

        int cyfraDziesiatek = liczba.cyfraDziesiatek();

        Assertions.assertEquals(1, cyfraDziesiatek);
    }

    @Test
    public void zwrociPierwszaCyfreZLewej2() {
        Liczba liczba = new Liczba("pqr3stu8vwx");

        int cyfraDziesiatek = liczba.cyfraDziesiatek();

        Assertions.assertEquals(3, cyfraDziesiatek);
    }

    @Test
    public void zwrociPierwszaCyfreZLewej3() {
        Liczba liczba = new Liczba("a1b2c3d4e5f");

        int cyfraDziesiatek = liczba.cyfraDziesiatek();

        Assertions.assertEquals(1, cyfraDziesiatek);
    }

    @Test
    public void zwrociPierwszaCyfreZLewej4() {
        Liczba liczba = new Liczba("treb7uchet");

        int cyfraDziesiatek = liczba.cyfraDziesiatek();

        Assertions.assertEquals(7, cyfraDziesiatek);
    }


}
