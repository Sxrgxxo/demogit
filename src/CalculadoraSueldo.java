import java.util.Scanner;

public class CalculadoraSueldo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese las horas trabajadas:");
        double horasTrabajadas = scanner.nextDouble();

        System.out.println("Ingrese la tarifa por hora:");
        double tarifaPorHora = scanner.nextDouble();

        double sueldoSemanal;

        if (horasTrabajadas <= 40) {
            sueldoSemanal = horasTrabajadas * tarifaPorHora;
        } else {
            double horasExtras = horasTrabajadas - 40;
            if (horasExtras <= 10) {
                sueldoSemanal = (40 * tarifaPorHora) + (horasExtras * tarifaPorHora * 2);
            } else {
                double horasExtrasTriples = horasExtras - 10;
                sueldoSemanal = (40 * tarifaPorHora) + (10 * tarifaPorHora * 2) + (horasExtrasTriples * tarifaPorHora * 3);
            }
        }

        System.out.printf("Sueldo Semanal: %.2f\n", sueldoSemanal);

        scanner.close();
    }
}
