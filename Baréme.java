package CONDITIONS;
import java.util.Scanner;

public class Baréme {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez la note (0 à 20) : ");
        int note = sc.nextInt();
        char resultat;

        if (note >= 16 && note <= 20) {
            resultat = 'A';
        } else if (note >= 14) {
            resultat = 'B';
        } else if (note >= 12) {
            resultat = 'C';
        } else if (note >= 10) {
            resultat = 'D';
        } else if (note >= 0) {
            resultat = 'F';
        } else {
            System.out.println("Note invalide !");
            sc.close();
            return;
        }

        System.out.println("Votre mention est : " + resultat);
        sc.close();
    }
}
