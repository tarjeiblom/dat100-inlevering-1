import java.util.Scanner;

public class O2 {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        for (int i = 1; i <= 10; i++) {
            int poeng;

            
            while (true) {
                System.out.println("Elev nr. " + i);
                System.out.print("Antall poeng: ");
                poeng = in.nextInt();

                if (poeng < 0) {
                    System.out.println("Feil: du kan ikkje få minus poeng");
                } else if (poeng > 100) {
                    System.out.println("Feil: du kan ikkje få meir enn 100 poeng");
                } else {
                    break;
                }
            }

            
            if (poeng <= 39) {
                System.out.println("Karakter: F");
            } else if (poeng <= 49) {
                System.out.println("Karakter: E");
            } else if (poeng <= 59) {
                System.out.println("Karakter: D");
            } else if (poeng <= 79) {
                System.out.println("Karakter: C");
            } else if (poeng <= 89) {
                System.out.println("Karakter: B");
            } else if (poeng <= 100) {
                System.out.println("Karakter: A");
            }

            System.out.println();
        }

        in.close();
    }
}
