import java.util.Scanner;

public class BoletaPago {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. String
        System.out.println("Ingrese el nombre del empleado:");
        String nombre = scanner.nextLine();

        // 2. byte
        System.out.println("Ingrese la edad:");
        byte edad = scanner.nextByte();

        // 3. short
        System.out.println("Ingrese el anio de ingreso:");
        short anioIngreso = scanner.nextShort();

        // 4. int
        System.out.println("Ingrese el ID del empleado:");
        int id = scanner.nextInt();

        // 5. long
        System.out.println("Ingrese el telefono:");
        long telefono = scanner.nextLong();

        // 6. float
        System.out.println("Ingrese la tarifa por hora:");
        float tarifaPorHora = scanner.nextFloat();

        // 7. double
        System.out.println("Ingrese las horas trabajadas:");
        double horasTrabajadas = scanner.nextDouble();

        // 8. boolean
        System.out.println("Tiene seguro (true/false):");
        boolean tieneSeguro = scanner.nextBoolean();

        // 9. char
        System.out.println("Ingrese el genero (M/F):");
        char genero = scanner.next().charAt(0);

        // Calculations
        double subtotal = horasTrabajadas * tarifaPorHora;

        // Simple discount logic:
        // If insured, 15% discount. If not, 10%.
        double porcentajeDescuento = tieneSeguro ? 15.0 : 10.0;
        double descuento = subtotal * (porcentajeDescuento / 100);
        double total = subtotal - descuento;

        // String methods
        String nombreMayus = nombre.toUpperCase();
        String generoStr = String.valueOf(genero).toLowerCase();

        System.out.println("\n--- BOLETA DE PAGO ---");
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombreMayus);
        System.out.println("Edad: " + edad);
        System.out.println("Anio Ingreso: " + anioIngreso);
        System.out.println("Telefono: " + telefono);
        System.out.println("Genero: " + generoStr);
        System.out.printf("Tarifa Hora: %.2f\n", tarifaPorHora);
        System.out.printf("Horas Trabajadas: %.2f\n", horasTrabajadas);
        System.out.println("Tiene Seguro: " + tieneSeguro);
        System.out.printf("Subtotal: %.2f\n", subtotal);
        System.out.printf("Descuento (%.2f%%): %.2f\n", porcentajeDescuento, descuento);
        System.out.printf("Total a Pagar: %.2f\n", total);
        System.out.println("----------------------");

        scanner.close();
    }
}
