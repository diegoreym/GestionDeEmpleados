package entidades;

public abstract class Empleado extends Persona {
    public static final double SUELDO_BASICO_CALCULO = 1050.0;
    private String fechaIngreso;
    private double salarioMensual;
    private int contadorFaltas;
    private int contadorTardanzas;

    public Empleado() {
    }

    public Empleado(String dni, String nombre, String apellido, String genero, String fechaNacimiento, String fechaIngreso, double salarioMensual) {
        super(dni, nombre, apellido, genero, fechaNacimiento);
        this.fechaIngreso = fechaIngreso;
        this.salarioMensual = salarioMensual;
        this.contadorFaltas = 0;
        this.contadorTardanzas = 0;
    }

    public String getFechaIngreso() {
        return this.fechaIngreso;
    }

    public void setFechaIngreso(String fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public double getSalarioMensual() {
        return this.salarioMensual;
    }

    public void setSalarioMensual(double salarioMensual) {
        this.salarioMensual = salarioMensual;
    }

    public int getContadorFaltas() {
        return this.contadorFaltas;
    }

    public void agregarFalta() {
        ++this.contadorFaltas;
    }

    public int getContadorTardanzas() {
        return this.contadorTardanzas;
    }

    public void agregarTardanza() {
        ++this.contadorTardanzas;
    }

    public double calcularDescuentos() {
        double valorDia = 35.0F;
        double valorTardanza = valorDia * 0.5F;
        return (double)this.contadorFaltas * valorDia + (double)this.contadorTardanzas * valorTardanza;
    }

    public abstract double calcularSueldoNeto();

    public String toString() {
        String var10000 = super.toString();
        return var10000 + " | Ingreso: " + this.fechaIngreso + " | Salario Base: " + this.salarioMensual;
    }
}