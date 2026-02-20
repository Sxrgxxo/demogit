import java.util.Scanner;

public class Bono {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese su edad: ");
        int edad = scanner.nextInt();

        System.out.print("Ingrese sus ingresos: ");
        double ingresos = scanner.nextDouble();

        if (edad >= 65) {
            if (ingresos <= 800) {
                System.out.println("Le corresponde el bono");
            } else {
                System.out.println("No le corresponde el bono");
            }
        } else {
            System.out.println("No le corresponde el bono");
        }

        scanner.close();
    }
}
