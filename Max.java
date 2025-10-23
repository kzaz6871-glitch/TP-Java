package CONDITIONS;

import java.util.Scanner;

public class Max {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Entrez le premier nombre : ");
        int a = sc.nextInt();

        System.out.print("Entrez le deuxième nombre : ");
        int b = sc.nextInt();

        System.out.print("Entrez le troisième nombre : ");
        int c = sc.nextInt();

        int max = a; // On suppose que 'a' est le plus grand

        if (b > max) {
            max = b;
        }

        if (c > max) {
            max = c;
        }

        System.out.println("Le plus grand nombre est : " + max);

        sc.close();
    }
}
