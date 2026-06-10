package logica;

import entidades.*;
import datos.*;
import interfaces.IRegistrableVenta;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase de Lógica de Negocio (BLL).
 * Realiza las validaciones y cálculos.
 * @author Armando
 */
public class GestorPersonal {

    // Formateador para manejo interno de fechas
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    // --- MÉTODOS DE VALIDACIÓN ---

    public static boolean esDniValido(String dni) {
        return dni != null && dni.matches("\\d{8}");
    }

    public static boolean esTextoValido(String texto) {
        // Validación de texto no vacío
        return texto != null && texto.trim().length() >= 2;
    }

    public static boolean sonFechasValidas(String fNacimiento, String fIngreso) {
        try {
            LocalDate nac = LocalDate.parse(fNacimiento, FMT);
            LocalDate ing = LocalDate.parse(fIngreso, FMT);
            LocalDate hoy = LocalDate.now();

            if (nac.isAfter(hoy) || ing.isAfter(hoy)) return false; // No fechas futuras
            if (ing.isBefore(nac)) return false; // No ingresar antes de nacer

            // Mayoría de edad (18 años)
            int edad = Period.between(nac, hoy).getYears();
            if (edad < 18) return false;

            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean existeEmpleado(String dni) {
        return Repositorio.buscarPorDni(dni) != null;
    }

    // --- MÉTODOS DE REGISTRO ---

    public static boolean registrarContratado(String dni, String nombre, String apellido,
                                              String genero, String fNac, String fIngreso, double salario) {

        if (!esDniValido(dni) || !esTextoValido(nombre) || !esTextoValido(apellido)) return false;
        if (salario <= 0 || !sonFechasValidas(fNac, fIngreso)) return false;

        if (existeEmpleado(dni)) return false; // Validar que no se registren empleados duplicados

        EmpleadoContratado nuevo = new EmpleadoContratado(dni, nombre, apellido, genero, fNac, fIngreso, salario);
        Repositorio.registrarEmpleado(nuevo);
        return true;
    }

    public static boolean registrarDestajo(String dni, String nombre, String apellido,
                                           String genero, String fNac, String fIngreso) {

        if (!esDniValido(dni) || !esTextoValido(nombre) || !esTextoValido(apellido)) return false;
        if (!sonFechasValidas(fNac, fIngreso)) return false;

        if (existeEmpleado(dni)) return false; // Validar que no se registren empleados duplicados

        EmpleadoDestajo nuevo = new EmpleadoDestajo(dni, nombre, apellido, genero, fNac, fIngreso);
        Repositorio.registrarEmpleado(nuevo);
        return true;
    }

    // --- ELIMINAR EMPLEADO ---

    public static int eliminarEmpleado(String dni) {
        if (!esDniValido(dni))
            return 1; //Dni no valido
        Empleado emp = Repositorio.buscarPorDni(dni);

        return Repositorio.eliminarEmpleado(dni);
    }

    // --- MÉTODOS OPERATIVOS ---

    public static boolean registrarIncidencia(String dni, String tipo) {
        Empleado emp = Repositorio.buscarPorDni(dni);

        if (emp == null) return false;

        if (tipo.equalsIgnoreCase("FALTA")) {
            emp.agregarFalta();
            return true;
        } else if (tipo.equalsIgnoreCase("TARDANZA")) {
            emp.agregarTardanza();
            return true;
        }
        return false;
    }

    public static boolean registrarVenta(String dni, String fecha, String cliente, double monto) {
        Empleado emp = Repositorio.buscarPorDni(dni);

        if (emp == null) return false;
        if (monto <= 0) return false;
        if (!esTextoValido(cliente)) return false; // Nombre de cliente no vacío

        try {
            LocalDate fechaVenta = LocalDate.parse(fecha, FMT);
            if (fechaVenta.isAfter(LocalDate.now())) return false; // No fechas futuras

            LocalDate fechaIngresoEmpleado = LocalDate.parse(emp.getFechaIngreso(), FMT);
            if (fechaIngresoEmpleado.isAfter(fechaVenta)) return false; // No venta antes de ingresar
        } catch (Exception e) {
            return false; // Error en formato de fecha
        }

        if (emp instanceof EmpleadoDestajo) {
            ((EmpleadoDestajo) emp).registrarVenta(fecha, cliente, monto);
            return true;
        }

        return false;
    }

    // LISTADOS
    // NOTA: Estos listados usan instanceof de forma necesaria para filtrar por tipo.

    public static ArrayList<EmpleadoContratado> listarContratados() {
        ArrayList<Empleado> todos = Repositorio.listarEmpleados();
        ArrayList<EmpleadoContratado> filtrados = new ArrayList<>();

        for (Empleado e : todos) {
            if (e instanceof EmpleadoContratado) {
                filtrados.add((EmpleadoContratado) e);
            }
        }
        return filtrados;
    }

    public static ArrayList<EmpleadoDestajo> listarDestajo() {
        ArrayList<Empleado> todos = Repositorio.listarEmpleados();
        ArrayList<EmpleadoDestajo> filtrados = new ArrayList<>();

        for (Empleado e : todos) {
            if (e instanceof EmpleadoDestajo) {
                filtrados.add((EmpleadoDestajo) e);
            }
        }
        return filtrados;
    }

    // Métodos polimórficos
    public static ArrayList<Empleado> listarTodos() {
        return Repositorio.listarEmpleados();
    }

    public static List<Venta> obtenerVentasPorDni(String dni) {
        Empleado emp = Repositorio.buscarPorDni(dni);

        if (emp != null && emp instanceof EmpleadoDestajo) {
            // Retorno seguro de la lista compuesta
            return ((EmpleadoDestajo) emp).getListaVentas();
        }
        return null;
    }

    public static Empleado buscarEmpleado(String dni) {
        return Repositorio.buscarPorDni(dni);
    }

    public static boolean hayEmpleados(){
        if (Repositorio.listarEmpleados().isEmpty())
            return false;
        return true;
    }

    public static boolean hayEmpleadosDestajo(){
        ArrayList<Empleado> todos = Repositorio.listarEmpleados();
        ArrayList<EmpleadoDestajo> filtrados = new ArrayList<>();

        for (Empleado e : todos) {
            if (e instanceof EmpleadoDestajo) {
                filtrados.add((EmpleadoDestajo) e);
            }
        }
        if (filtrados.isEmpty())
            return false;
        return true;
    }
}