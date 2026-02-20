import java.util.Scanner;

public class Nota {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese una nota: ");
        double nota = scanner.nextDouble();

        if (nota >= 12) {
            System.out.println("Aprobado");
            if (nota > 15) {
                System.out.println("¡Muy bien hecho!");
                if (nota >= 18) {
                    System.out.println("Felicitaciones");
                }
            }
        }
    }
}
