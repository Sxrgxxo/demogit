import java.util.Scanner;

public class CambioProducto {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese el precio del producto:");
        double precioProducto = scanner.nextDouble();

        System.out.println("Ingrese el número de día (1: Lunes, 2: Martes, 3: Miércoles, 4: Jueves, etc.):");
        int numeroDia = scanner.nextInt();

        // Evaluar si procede el cambio
        if ((precioProducto >= 50 && precioProducto <= 80 && numeroDia == 1) ||
            (precioProducto >= 120 && numeroDia != 3 && numeroDia != 4)) {
            System.out.println("Procede");
        } else {
            System.out.println("No Procede");
        }

        scanner.close();
    }
}
