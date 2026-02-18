import java.util.Scanner;

public class BoletaPago {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese el nombre del empleado:");
        String nombre = scanner.nextLine();

        System.out.println("Ingrese las horas trabajadas:");
        double horasTrabajadas = scanner.nextDouble();

        System.out.println("Ingrese la tarifa por hora:");
        double tarifaPorHora = scanner.nextDouble();

        System.out.println("Ingrese el porcentaje de descuento:");
        double porcentajeDescuento = scanner.nextDouble();

        double subtotal = horasTrabajadas * tarifaPorHora;
        double descuento = subtotal * (porcentajeDescuento / 100);
        double total = subtotal - descuento;

        System.out.println("\n--- BOLETA DE PAGO ---");
        System.out.println("Nombre del Empleado: " + nombre);
        System.out.printf("Subtotal: %.2f\n", subtotal);
        System.out.printf("Descuento (%.2f%%): %.2f\n", porcentajeDescuento, descuento);
        System.out.printf("Total a Pagar: %.2f\n", total);
        System.out.println("----------------------");

        scanner.close();
    }
}
