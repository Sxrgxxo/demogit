import java.util.Scanner;

public class Evaluacion {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese la puntuación (0-10):");
        int puntuacion = scanner.nextInt();

        switch (puntuacion) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
                System.out.println("descartado");
                break;
            case 5:
                System.out.println("en suspenso");
                break;
            case 6:
                System.out.println("aceptable");
                break;
            case 7:
            case 8:
                System.out.println("notable");
                break;
            case 9:
            case 10:
                System.out.println("sobresaliente");
                break;
            default:
                System.out.println("Puntuación inválida. Debe estar entre 0 y 10.");
                break;
        }

        scanner.close();
    }
}
