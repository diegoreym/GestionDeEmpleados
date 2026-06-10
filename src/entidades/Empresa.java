package entidades;

import java.util.ArrayList;

/**
 * Clase que maneja la lista de empleados de la empresa
 * elimina y agrega empleados
 * @Author Diego Reymundo
 */
public class Empresa {
    private String razonSocial;
    private String ruc;

    // Agregación : La empresa tiene una lista de empleado, Los empleados son personas independientes
    private ArrayList<Empleado> empleados;

    public Empresa(String razonSocial, String ruc) {
        this.razonSocial = razonSocial;
        this.ruc = ruc;
        this.empleados = new ArrayList<>(); // Inicializamos la lista vacía
    }

    // Método para contratar empleados
    public void contratarEmpleado(Empleado e) {
        this.empleados.add(e);
    }

    // Método para ELIMINAR por DNI
    // Al eliminarlo de la lista, el objeto empleado no se destruye, solo sale de la empresa.
    public int despedirEmpleado(String dni) {
        for (int i = 0; i < empleados.size(); i++) {
            if (empleados.get(i).getDni().equals(dni)) {
                empleados.remove(i);
                return 0; //Empleado despedido exitosamente
            }
        }
        return -1; //No se encontraron empleados con ese DNI
    }

    // Método para obtener la lista de empleados
    public ArrayList<Empleado> getEmpleados() {
        return empleados;
    }

    public Empleado buscarEmpleadoPorDni(String dni) {
        for (Empleado e : empleados) {
            if (e.getDni().equals(dni)) {
                return e;
            }
        }
        return null;
    }
}