import java.util.Scanner;

public class ProgresionAritmetica {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese el primer número (n1):");
        if (scanner.hasNextInt()) {
            int n1 = scanner.nextInt();
            System.out.println("Ingrese el segundo número (n2):");
            if (scanner.hasNextInt()) {
                int n2 = scanner.nextInt();
                System.out.println("Ingrese el tercer número (n3):");
                if (scanner.hasNextInt()) {
                    int n3 = scanner.nextInt();

                    int d1 = n2 - n1;
                    int d2 = n3 - n2;

                    if (d1 == d2) {
                        System.out.println("Los números están en progresión aritmética.");
                    } else {
                        System.out.println("Los números NO están en progresión aritmética.");
                    }
                } else {
                    System.out.println("Error: Entrada no válida para n3.");
                }
            } else {
                System.out.println("Error: Entrada no válida para n2.");
            }
        } else {
            System.out.println("Error: Entrada no válida para n1.");
        }
        scanner.close();
    }
}
