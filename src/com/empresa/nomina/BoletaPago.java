package com.empresa.nomina;

public class BoletaPago {
    private String nombreEmpleado;
    private int horasTrabajadas;
    private double tarifaPorHora;
    private double porcentajeDescuento;

    public BoletaPago(String nombreEmpleado, int horasTrabajadas, double tarifaPorHora, double porcentajeDescuento) {
        this.nombreEmpleado = nombreEmpleado;
        this.horasTrabajadas = horasTrabajadas;
        this.tarifaPorHora = tarifaPorHora;
        this.porcentajeDescuento = porcentajeDescuento;
    }

    public double calcularSubtotal() {
        return horasTrabajadas * tarifaPorHora;
    }

    public double calcularDescuento() {
        return calcularSubtotal() * (porcentajeDescuento / 100);
    }

    public double calcularTotal() {
        return calcularSubtotal() - calcularDescuento();
    }

    public void imprimirBoleta() {
        System.out.println("----- Boleta de Pago -----");
        System.out.println("Empleado: " + nombreEmpleado);
        System.out.println("Horas Trabajadas: " + horasTrabajadas);
        System.out.println("Tarifa por Hora: " + tarifaPorHora);
        System.out.println("Subtotal: " + String.format("%.2f", calcularSubtotal()));
        System.out.println("Descuento (" + porcentajeDescuento + "%): " + String.format("%.2f", calcularDescuento()));
        System.out.println("Total a Pagar: " + String.format("%.2f", calcularTotal()));
        System.out.println("--------------------------");
    }
}
