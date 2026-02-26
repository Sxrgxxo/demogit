import java.util.Scanner;
import java.util.Random;

public class NumerosAleatorios {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Ingrese la cantidad de números (N): ");
        if (!scanner.hasNextInt()) {
            System.out.println("Error: Debe ingresar un número entero válido.");
            return;
        }
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("Error: La cantidad de números debe ser mayor a 0.");
            return;
        }

        int[] numeros = new int[n];

        // 1. Llenar el arreglo utilizando la estructura FOR
        for (int i = 0; i < n; i++) {
            numeros[i] = random.nextInt(100); // Genera números entre 0 y 99
        }

        // 2. Acumular en una cadena utilizando StringBuilder y la estructura WHILE
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < n) {
            sb.append(numeros[i]);
            if (i < n - 1) {
                sb.append(", ");
            }
            i++;
        }

        System.out.println("Números generados: " + sb.toString());

        // 3. Calcular la suma utilizando la estructura DO-WHILE
        long suma = 0;
        int j = 0;
        do {
            suma += numeros[j];
            j++;
        } while (j < n);

        System.out.println("Suma de los números: " + suma);

        scanner.close();
    }
}
