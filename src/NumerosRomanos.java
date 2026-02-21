import java.util.Scanner;

public class NumerosRomanos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese un número entero entre 1 y 50:");
        if (scanner.hasNextInt()) {
            int numero = scanner.nextInt();

            if (numero < 1 || numero > 50) {
                System.out.println("Error: El número debe estar entre 1 y 50.");
            } else {
                int decenas = numero / 10;
                int unidades = numero % 10;
                String romano = "";

                // Convertir decenas
                switch (decenas) {
                    case 1: romano += "X"; break;
                    case 2: romano += "XX"; break;
                    case 3: romano += "XXX"; break;
                    case 4: romano += "XL"; break;
                    case 5: romano += "L"; break;
                }

                // Convertir unidades
                switch (unidades) {
                    case 1: romano += "I"; break;
                    case 2: romano += "II"; break;
                    case 3: romano += "III"; break;
                    case 4: romano += "IV"; break;
                    case 5: romano += "V"; break;
                    case 6: romano += "VI"; break;
                    case 7: romano += "VII"; break;
                    case 8: romano += "VIII"; break;
                    case 9: romano += "IX"; break;
                }

                // Consumir el salto de línea pendiente
                scanner.nextLine();

                System.out.println("¿Desea mostrar el valor en mayúsculas o minúsculas? (M/m)");
                String opcion = scanner.nextLine().trim();

                // Usar operador condicional para determinar el formato
                // Si la opción es 'm' o "minúsculas", convertir a minúsculas.
                // Por defecto o si es 'M', mantener mayúsculas (que es el formato base).

                boolean minusculas = opcion.equals("m") || opcion.equalsIgnoreCase("minúsculas") || opcion.equalsIgnoreCase("minusculas");

                // Aplicar toUpperCase o toLowerCase según la elección
                String resultadoFinal = minusculas ? romano.toLowerCase() : romano.toUpperCase();

                System.out.println("El número romano es: " + resultadoFinal);
            }

        } else {
            System.out.println("Error: Entrada no válida.");
        }

        scanner.close();
    }
}
