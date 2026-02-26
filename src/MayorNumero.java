import java.util.Scanner;

public class MayorNumero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numero;
        int max = 0;

        do {
            System.out.print("Ingrese un número entero positivo (0 o negativo para terminar): ");
            while (!scanner.hasNextInt()) {
                System.out.println("Entrada no válida. Por favor ingrese un número entero.");
                scanner.next();
                System.out.print("Ingrese un número entero positivo (0 o negativo para terminar): ");
            }
            numero = scanner.nextInt();

            if (numero > 0) {
                if (numero > max) {
                    max = numero;
                }
            }
        } while (numero > 0);

        System.out.println("El número mayor ingresado es: " + max);
    }
}
