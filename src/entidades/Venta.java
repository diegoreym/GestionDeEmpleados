/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

public class Venta {
    // Atributos finales para asegurar la inmutabilidad
    private final String fecha;
    private final String nombreCliente;
    private final double monto;

    // Se elimina el constructor vacío

    public Venta(String fecha, String nombreCliente, double monto) {
        this.fecha = fecha;
        this.nombreCliente = nombreCliente;
        this.monto = monto;
    }

    public String getFecha() {
        return this.fecha;
    }

    public String getNombreCliente() {
        return this.nombreCliente;
    }

    public double getMonto() {
        return this.monto;
    }

    // Se eliminan los setters

    @Override
    public String toString() {
        return "Fecha : " + this.fecha + "| Cliente " + this.nombreCliente + "| Monto S/." + this.monto;
    }
}
