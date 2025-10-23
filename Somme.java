import java.util.Scanner;
public class Somme {
    public static void main(String[] args) {
        int a, b;
        Scanner sc = new Scanner(System.in);

        System.out.print("enter a: ");
        a = sc.nextInt();

        System.out.print("enter b: ");
        b = sc.nextInt();

        System.out.println("la somme de a et b est: " + (a + b));
    }
}
