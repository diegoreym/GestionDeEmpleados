package datos;

import entidades.Empleado;
import entidades.Empresa;
import java.util.ArrayList;

/**
 * Clase de persistencia (Datos).
 * Ahora contiene una instancia de la clase EMPRESA para cumplir con la Agregación.
 * @Armando
 */
public class Repositorio {

    // Instanciamos la empresa (Objeto contenedor principal)
    // La clase Empresa administra el sistema de empleados
    private static Empresa empresa = new Empresa("Soluciones XYZ S.A.C.", "20555123451");

    // --- MÉTODOS DELEGADOS (El repositorio llama a la empresa) ---

    public static void registrarEmpleado(Empleado e) {
        empresa.contratarEmpleado(e);
    }

    public static int eliminarEmpleado(String dni) {
        return empresa.despedirEmpleado(dni);
    }

    public static Empleado buscarPorDni(String dni) {
        return empresa.buscarEmpleadoPorDni(dni);
    }

    public static ArrayList<Empleado> listarEmpleados() {
        return empresa.getEmpleados();
    }
}