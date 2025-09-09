import java.util.Scanner;

public class O3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Skriv eit tall som er større en 0: ");
        int n = in.nextInt();
        
                if (n <= 0) {
            System.out.println("du må ha eit tall som er høgare en 0");
        } else {
            long f = 1;

            for (int i = 1; i <= n; i++) {
                f *= i;
            }

            System.out.println(n + " != " + f);
        }

        in.close();
    }
}