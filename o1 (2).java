import java.util.Scanner;

public class o1 {
    
    public static void main(String[] args) {
        
        Scanner in = new Scanner(System.in);
        
        System.out.print("Bruttoinntekt: ");
        int inntekt = in.nextInt();
        double trinnA = 0.017;
        double trinnB = 0.040;
        double trinnC = 0.137;
        double trinnD = 0.167;
        double trinnE = 0.177;
        
        if (inntekt <= 217400) {
            System.out.println("ingen trinnskatt");
        } else if (inntekt <= 306050) {
            System.out.println("skatt(trinnskatt) på: " + inntekt*trinnA);
        } else if (inntekt <= 697150) {
             System.out.println("skatt(trinnskatt) på: " + inntekt*trinnB);
        } else if (inntekt <= 942400) {
            System.out.println("skatt(trinnskatt) på: " + inntekt*trinnC);
        } else if (inntekt <= 1410750) {
            System.out.println("skatt(trinnskatt) på: " + inntekt*trinnD);
        } else if (inntekt > 1410750) {
            System.out.println("skatt(trinnskatt) på: " + inntekt*trinnE);
        }
        
        
        
        
        in.close();
    }
}
