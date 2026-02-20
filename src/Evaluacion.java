import java.util.Scanner;

public class Evaluacion {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese la puntuación (0-10): ");

        if (scanner.hasNextInt()) {
            int puntuacion = scanner.nextInt();

            if (puntuacion >= 0 && puntuacion <= 4) {
                System.out.println("descartado");
            } else if (puntuacion == 5) {
                System.out.println("en suspenso");
            } else if (puntuacion == 6) {
                System.out.println("aceptable");
            } else if (puntuacion == 7 || puntuacion == 8) {
                System.out.println("notable");
            } else if (puntuacion == 9 || puntuacion == 10) {
                System.out.println("sobresaliente");
            } else {
                System.out.println("Puntuación inválida.");
            }
        } else {
            System.out.println("Entrada inválida.");
        }
    }
}
