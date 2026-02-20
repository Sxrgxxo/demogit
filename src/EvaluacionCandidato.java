import java.util.Scanner;

public class EvaluacionCandidato {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese la puntuación del candidato (0-10):");
        int puntuacion = scanner.nextInt();

        if (puntuacion < 0 || puntuacion > 10) {
            System.out.println("Puntuación inválida");
        } else if (puntuacion <= 4) {
            System.out.println("descartado");
        } else if (puntuacion == 5) {
            System.out.println("en suspenso");
        } else if (puntuacion == 6) {
            System.out.println("aceptable");
        } else if (puntuacion <= 8) {
            System.out.println("notable");
        } else {
            System.out.println("sobresaliente");
        }

        scanner.close();
    }
}
