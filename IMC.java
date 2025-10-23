import java.util.Scanner;

public class IMC {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double masse, taille, imc;

        System.out.print("Entrez votre masse en kg : ");
        masse = sc.nextDouble();

        System.out.print("Entrez votre taille en m : ");
        taille = sc.nextDouble();

        imc = masse / (taille * taille);

        System.out.printf("Votre IMC est : %.2f\n", imc);

        sc.close();
    }
}
