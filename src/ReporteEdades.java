import java.util.Scanner;
import java.util.Arrays;

class Persona implements Comparable<Persona> {
    String nombre;
    int edad;

    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    @Override
    public int compareTo(Persona otra) {
        return Integer.compare(this.edad, otra.edad);
    }
}

public class ReporteEdades {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Persona[] personas = new Persona[5];

        for (int i = 0; i < 5; i++) {
            System.out.println("Ingrese el nombre de la persona " + (i + 1) + ":");
            String nombre = scanner.nextLine();

            System.out.println("Ingrese la edad de " + nombre + ":");
            int edad = scanner.nextInt();
            scanner.nextLine(); // Consumir el salto de línea

            personas[i] = new Persona(nombre, edad);
        }

        Arrays.sort(personas);

        System.out.println("\n+----------------------+------+");
        System.out.println("| Nombre               | Edad |");
        System.out.println("+----------------------+------+");
        for (Persona p : personas) {
            System.out.printf("| %-20s | %-4d |\n", p.nombre, p.edad);
        }
        System.out.println("+----------------------+------+");

        scanner.close();
    }
}
