import java.util.Scanner;

public class CalculadoraTiempo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese la hora (0-23):");
        int horas = scanner.nextInt();

        System.out.println("Ingrese los minutos (0-59):");
        int minutos = scanner.nextInt();

        System.out.println("Ingrese los segundos (0-59):");
        int segundos = scanner.nextInt();

        // Validación de horas
        if (horas < 0 || horas > 23) {
            System.out.println("Error: La hora debe estar entre 0 y 23.");
        } else {
            // Validación de minutos
            if (minutos < 0 || minutos > 59) {
                System.out.println("Error: Los minutos deben estar entre 0 y 59.");
            } else {
                // Validación de segundos
                if (segundos < 0 || segundos > 59) {
                    System.out.println("Error: Los segundos deben estar entre 0 y 59.");
                } else {
                    // Cálculo de la hora siguiente
                    segundos = segundos + 1;
                    if (segundos == 60) {
                        segundos = 0;
                        minutos = minutos + 1;
                        if (minutos == 60) {
                            minutos = 0;
                            horas = horas + 1;
                            if (horas == 24) {
                                horas = 0;
                            }
                        }
                    }

                    // Formato HH:mm:ss
                    System.out.printf("La hora un segundo después es: %02d:%02d:%02d%n", horas, minutos, segundos);
                }
            }
        }

        scanner.close();
    }
}
