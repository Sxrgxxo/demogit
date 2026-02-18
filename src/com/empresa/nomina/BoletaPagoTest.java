package com.empresa.nomina;

public class BoletaPagoTest {
    public static void main(String[] args) {
        BoletaPago boleta = new BoletaPago("Test User", 100, 20.0, 10.0);

        double expectedSubtotal = 2000.0;
        double expectedDescuento = 200.0;
        double expectedTotal = 1800.0;

        if (Math.abs(boleta.calcularSubtotal() - expectedSubtotal) > 0.001) {
            System.err.println("Subtotal calculation failed");
            System.exit(1);
        }

        if (Math.abs(boleta.calcularDescuento() - expectedDescuento) > 0.001) {
            System.err.println("Discount calculation failed");
            System.exit(1);
        }

        if (Math.abs(boleta.calcularTotal() - expectedTotal) > 0.001) {
            System.err.println("Total calculation failed");
            System.exit(1);
        }

        System.out.println("All tests passed!");
    }
}
