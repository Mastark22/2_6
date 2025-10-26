// import static org.junit.jupiter.api.Assertions.assertEquals;

// import org.junit.jupiter.api.Test;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Podaj liczbę: ");
        int liczba = scanner.nextInt();

        if (liczba <= 1) {
            System.out.println("To nie jest liczba pierwsza.");
            return;
        }

        boolean pierwsza = true;
        for (int i = 2; i <= Math.sqrt(liczba); i++) {
            if (liczba % i == 0) {
                pierwsza = false;
                break;
            }
        }

        if (pierwsza) {
            System.out.println("Liczba " + liczba + " jest liczbą pierwszą.");
        } else {
            System.out.println("Liczba " + liczba + " nie jest liczbą pierwszą.");
        }
    }
  // @Test
  // void addition() {
  //     assertEquals(2, 1 + 1);
  // }
}