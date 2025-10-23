import java.util.Scanner;

public class Aire {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double r;

        System.out.println("Entrez le rayon :");
        r = sc.nextDouble();

        double air = Math.PI * r * r;
        System.out.println("Air = " + air);

        sc.close();
    }
}

