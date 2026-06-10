package entidades;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

/**
 * Clase para empleados con contrato fijo.
 * Su sueldo depende de su antigüedad en la empresa.
 * @author Diego Reymundo
 */
public class EmpleadoContratado extends Empleado {
    public EmpleadoContratado() {
        super();
    }

    public EmpleadoContratado(String dni, String nombre, String apellido, String genero, 
                              String fechaNacimiento, String fechaIngreso, double salarioMensual) {
        super(dni, nombre, apellido, genero, fechaNacimiento, fechaIngreso, salarioMensual);
    }

    

    /**
     * Calcula los años de servicio.
     */
    public int calcularAniosAntiguedad() {
        try {
            // Formateador para leer la fecha "dd/mm/aaaa"
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            
            // Convertimos el String fechaIngreso a un objeto fecha real
            LocalDate fechaIng = LocalDate.parse(this.getFechaIngreso(), fmt);
            LocalDate fechaActual = LocalDate.now(); // Fecha de hoy
            
            // Calculamos la diferencia
            Period periodo = Period.between(fechaIng, fechaActual);
            return periodo.getYears(); // Retorna solo los años completos
            
        } catch (Exception e) {
            // Si la fecha está mal escrita, asumimos 0 años 
            System.err.println("Error al procesar fecha de ingreso: " + this.getFechaIngreso());
            return 0;
        }
    }

    /**
     * Calcula la bonificación .
     * 0-3 años: 5% | 4-7 años: 10% | 8-15 años: 15% | >15 años: 20%
     */
    public double calcularBonificacion() {
        int anios = calcularAniosAntiguedad();
        double porcentaje = 0.0;

        if (anios >= 0 && anios <= 3) {
            porcentaje = 0.05;
        } else if (anios >= 4 && anios <= 7) {
            porcentaje = 0.10;
        } else if (anios >= 8 && anios <= 15) {
            porcentaje = 0.15;
        } else if (anios > 15) {
            porcentaje = 0.20;
        }
        return getSalarioMensual() * porcentaje;
    }

    /**
     * Implementación del sueldo neto para contratados.
     */
    @Override
    public double calcularSueldoNeto() {
        double sueldoBasico = getSalarioMensual();
        double bonificacion = calcularBonificacion();
        double descuentos = calcularDescuentos(); // Heredado de Empleado
        
        return (sueldoBasico + bonificacion) - descuentos;
    }

    @Override
    public String toString() {
        return super.toString() + " | TIPO: Contratado | Antiguedad: " + calcularAniosAntiguedad() + " anios";
    }
}