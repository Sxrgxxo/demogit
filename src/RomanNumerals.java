import java.util.Scanner;

public class RomanNumerals {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese un número entero entre 1 y 50:");
        if (!scanner.hasNextInt()) {
            System.out.println("Error: No ingresó un número entero.");
            return;
        }
        int number = scanner.nextInt();
        scanner.nextLine(); // Consumir el salto de línea

        if (number < 1 || number > 50) {
            System.out.println("Error: El número debe estar entre 1 y 50.");
            return;
        }

        String roman = convertToRoman(number);

        System.out.println("¿Desea mostrar el valor en mayúsculas o minúsculas? (M/m)");
        String option = scanner.nextLine().trim();

        if (option.equalsIgnoreCase("M") || option.equalsIgnoreCase("MAYUSCULAS") || option.equalsIgnoreCase("MAYÚSCULAS")) {
             System.out.println("Resultado: " + roman.toUpperCase());
        } else if (option.equalsIgnoreCase("m") || option.equalsIgnoreCase("MINUSCULAS") || option.equalsIgnoreCase("MINÚSCULAS")) {
             System.out.println("Resultado: " + roman.toLowerCase());
        } else {
             // Default behavior if input is ambiguous, maybe just print as is or default to upper?
             // The prompt says "Preguntar al usuario si desea mostrar el valor en mayúsculas o minúsculas".
             // I'll assume M for Upper, m for Lower.
             // If user types 'minusculas', it should work.
             if (option.toLowerCase().startsWith("min")) {
                 System.out.println("Resultado: " + roman.toLowerCase());
             } else {
                 System.out.println("Resultado: " + roman.toUpperCase());
             }
        }

        scanner.close();
    }

    public static String convertToRoman(int n) {
        if (n < 1 || n > 50) {
            return "";
        }

        String[] units = {"", "I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX"};
        String[] tens = {"", "X", "XX", "XXX", "XL", "L"};

        return tens[n / 10] + units[n % 10];
    }
}
