import java.util.Scanner;

public class ProgresionAritmetica {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese el primer número (n1):");
        int n1 = scanner.nextInt();

        System.out.println("Ingrese el segundo número (n2):");
        int n2 = scanner.nextInt();

        System.out.println("Ingrese el tercer número (n3):");
        int n3 = scanner.nextInt();

        if ((n2 - n1) == (n3 - n2)) {
            System.out.println("Están en progresión aritmética.");
        } else {
            System.out.println("No están en progresión aritmética.");
        }

        scanner.close();
    }
}
