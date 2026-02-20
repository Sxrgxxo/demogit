import java.util.Scanner;

public class DiasDelMes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese el mes (1-12):");
        int mes = scanner.nextInt();

        System.out.println("Ingrese el año:");
        int anio = scanner.nextInt();

        if (mes < 1 || mes > 12) {
            System.out.println("Mes inválido. Debe ser entre 1 y 12.");
        } else if (anio < 1) {
             System.out.println("Año inválido. Debe ser mayor a 0.");
        } else {
            int dias = 0;
            switch (mes) {
                case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                    dias = 31;
                    break;
                case 4: case 6: case 9: case 11:
                    dias = 30;
                    break;
                case 2:
                    if ((anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0)) {
                        dias = 29;
                    } else {
                        dias = 28;
                    }
                    break;
            }
            System.out.println("El mes " + mes + " del año " + anio + " tiene " + dias + " días.");
        }

        scanner.close();
    }
}
