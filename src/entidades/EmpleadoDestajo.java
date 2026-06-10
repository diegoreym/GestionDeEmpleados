package entidades;

import interfaces.IRegistrableVenta;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// La clase es concreta e implementa el Polimorfismo y la Composición
public class EmpleadoDestajo extends Empleado implements IRegistrableVenta {

    private final List<Venta> listaVentas;

    public EmpleadoDestajo() {
        super();
        this.listaVentas = new ArrayList<>();
    }

    public EmpleadoDestajo(String dni, String nombre, String apellido, String genero,
                           String fechaNacimiento, String fechaIngreso) {

        super(dni, nombre, apellido, genero, fechaNacimiento, fechaIngreso, 0.0);
        this.listaVentas = new ArrayList<>();
    }

    // IMPLEMENTACIÓN IRegistrableVenta (Creación de Composición)
    @Override
    public void registrarVenta(String fecha, String cliente, double monto) {
        Venta nuevaVenta = new Venta(fecha, cliente, monto);
        this.listaVentas.add(nuevaVenta);
    }

    // IMPLEMENTACIÓN IRegistrableVenta (Acceso seguro a la Composición)
    @Override
    public List<Venta> getListaVentas() {
        return Collections.unmodifiableList(this.listaVentas);
    }

    public double calcularComision() {
        double sumaMontos = 0.0;

        for (Venta v : listaVentas) {
            sumaMontos += v.getMonto();
        }

        return sumaMontos * 0.20;
    }

    // Implementación del polimorfismo
    @Override
    public double calcularSueldoNeto() {
        double comision = calcularComision();
        double descuentos = calcularDescuentos();

        double sueldoNeto = comision - descuentos;

        if (sueldoNeto < 0) {
            return 0.0;
        }
        return sueldoNeto;
    }

    @Override
    public String toString() {
        return super.toString() + " | TIPO: Destajo | Ventas: " + listaVentas.size();
    }
}