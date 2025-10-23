import java.util.Scanner;

public class Conversion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double c, f;

        System.out.print("Entrez la temperature en Celsius : ");
        c = sc.nextDouble();

        f = (c * 9/5) + 32;
        System.out.println("La temperature en Fahrenheit est : " + f);

        sc.close();
    }
}
