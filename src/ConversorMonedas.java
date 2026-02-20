import java.util.Scanner;

public class ConversorMonedas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Seleccione la moneda de origen:");
        System.out.println("1. Soles");
        System.out.println("2. Dólares");
        System.out.println("3. Euros");
        int origen = scanner.nextInt();

        System.out.println("Seleccione la moneda de destino:");
        System.out.println("1. Soles");
        System.out.println("2. Dólares");
        System.out.println("3. Euros");
        int destino = scanner.nextInt();

        System.out.println("Ingrese el monto a convertir:");
        double monto = scanner.nextDouble();

        double resultado = 0;

        switch (origen) {
            case 1: // Soles
                switch (destino) {
                    case 1:
                        resultado = monto;
                        break;
                    case 2:
                        resultado = monto / 3.82;
                        break; // Dolares
                    case 3:
                        resultado = monto / 4.17;
                        break; // Euros
                    default:
                        System.out.println("Opción de destino no válida");
                        return;
                }
                break;
            case 2: // Dolares
                switch (destino) {
                    case 1:
                        resultado = monto * 3.82;
                        break; // Soles
                    case 2:
                        resultado = monto;
                        break;
                    case 3:
                        resultado = (monto * 3.82) / 4.17;
                        break; // Euros
                    default:
                        System.out.println("Opción de destino no válida");
                        return;
                }
                break;
            case 3: // Euros
                switch (destino) {
                    case 1:
                        resultado = monto * 4.17;
                        break; // Soles
                    case 2:
                        resultado = (monto * 4.17) / 3.82;
                        break; // Dolares
                    case 3:
                        resultado = monto;
                        break;
                    default:
                        System.out.println("Opción de destino no válida");
                        return;
                }
                break;
            default:
                System.out.println("Opción de origen no válida");
                return;
        }

        System.out.printf("Monto convertido: %.2f\n", resultado);
        scanner.close();
    }
}
