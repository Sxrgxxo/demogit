package com.empresa.nomina;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese el nombre del empleado:");
        String nombre = scanner.nextLine();

        System.out.println("Ingrese las horas trabajadas:");
        int horas = scanner.nextInt();

        System.out.println("Ingrese la tarifa por hora:");
        double tarifa = scanner.nextDouble();

        System.out.println("Ingrese el porcentaje de descuento:");
        double descuento = scanner.nextDouble();

        BoletaPago boleta = new BoletaPago(nombre, horas, tarifa, descuento);
        boleta.imprimirBoleta();

        scanner.close();
    }
}
