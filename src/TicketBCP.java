import java.util.Scanner;

public class TicketBCP {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // --- ENCABEZADO ---
        String banco = "Banco de Crédito del Perú (BCP)";
        System.out.println("--- " + banco.toUpperCase() + " ---");
        System.out.println("     AGENTE BCP - TICKET DE OPERACIÓN     ");
        System.out.println("------------------------------------------");

        // --- LECTURA DE DATOS ---
        System.out.print("Ingrese el nombre del cliente: ");
        String nombreCliente = scanner.nextLine();

        System.out.print("Ingrese el número de cuenta (long): ");
        long numeroCuenta = scanner.nextLong();

        System.out.print("Ingrese el número de operación (int): ");
        int numeroOperacion = scanner.nextInt();

        System.out.print("Ingrese el día de la operación (byte): ");
        byte dia = scanner.nextByte();

        System.out.print("Ingrese el año de la operación (short): ");
        short anio = scanner.nextShort();

        System.out.print("Ingrese la tasa de cambio (float): ");
        float tasaCambio = scanner.nextFloat();

        System.out.print("Ingrese el monto de la operación (double): ");
        double monto = scanner.nextDouble();

        System.out.print("Ingrese la moneda ('S' para Soles, 'D' para Dólares) (char): ");
        char moneda = scanner.next().charAt(0);

        System.out.print("¿Desea copia del voucher? (true/false) (boolean): ");
        boolean deseaCopia = scanner.nextBoolean();

        // --- PROCESAMIENTO ---
        String nombreMayus = nombreCliente.toUpperCase();
        String mensajeFooter = "Gracias por su preferencia.";
        String mensajeFooterMinus = mensajeFooter.toLowerCase();

        // --- SALIDA ---
        System.out.println("\n------------------------------------------");
        System.out.println("          DETALLE DE OPERACIÓN           ");
        System.out.println("------------------------------------------");
        System.out.println("BANCO:           " + banco);
        System.out.println("CLIENTE:         " + nombreMayus);
        System.out.println("CUENTA:          " + numeroCuenta);
        System.out.println("NRO OPERACIÓN:   " + numeroOperacion);
        System.out.println("FECHA:           " + dia + "/Mar/" + anio); // Assuming March for simplicity or just printing day/year
        System.out.printf("MONTO:           %.2f %c\n", monto, moneda);
        System.out.printf("TASA CAMBIO:     %.2f\n", tasaCambio);
        System.out.println("COPIA VOUCHER:   " + (deseaCopia ? "SI" : "NO"));
        System.out.println("------------------------------------------");
        System.out.println("        " + mensajeFooterMinus);
        System.out.println("------------------------------------------");

        scanner.close();
    }
}
