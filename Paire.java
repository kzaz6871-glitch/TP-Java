package CONDITIONS;

import java.util.Scanner;

public class Paire {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int nombre;

        System.out.print("Entrez un nombre entier : ");
        nombre = sc.nextInt();

        if (nombre % 2 == 0) {
            System.out.println("Le nombre est pair.");
        } else {
            System.out.println("Le nombre est impair.");
        }

        sc.close();
    }
}
