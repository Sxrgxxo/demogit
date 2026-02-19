import java.util.Scanner;

public class Jubilacion {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese el sexo (hombre/mujer):");
        String sexo = scanner.nextLine().trim();

        System.out.println("Ingrese la edad:");
        int edad = scanner.nextInt();

        // Convert input to lowercase for case-insensitive comparison
        String sexoLower = sexo.toLowerCase();

        if (sexoLower.equals("hombre")) {
            if (edad >= 65) {
                System.out.println("Puede jubilarse");
            } else {
                System.out.println("No puede jubilarse");
            }
        } else if (sexoLower.equals("mujer")) {
            if (edad >= 60) {
                System.out.println("Puede jubilarse");
            } else {
                System.out.println("No puede jubilarse");
            }
        } else {
            System.out.println("Sexo no valido");
        }

        scanner.close();
    }
}
