package presentacion;

import java.util.ArrayList;
import java.util.Scanner;
import logica.GestorPersonal;
import entidades.EmpleadoContratado;
import entidades.EmpleadoDestajo;
import entidades.Venta;
import java.util.List;

/**
 * Capa de presentación del sistema Empresa XYZ.
 * @author DiegoRey
 */
public class Principal {

    private static Scanner sc = new Scanner(System.in);

    //Funcion 01

    public static void registrarEmpleado() {
        System.out.println("\n\t------------- REGISTRO DE EMPLEADO ---------------");
        System.out.println("\t Seleccione el tipo de empleado:");
        System.out.println("\t 1. Contratado (Sueldo Fijo + Bonos)");
        System.out.println("\t 2. A Destajo (Comision por Ventas)");
        System.out.print("\t Opcion: ");
        int tipo = sc.nextInt();
        sc.nextLine(); 

        if (tipo != 1 && tipo != 2) {
            System.out.println("\n\t Error: Caracter no valido");
            return;
        }

        System.out.print("\n\t DNI (8 digitos): ");
        String dni = sc.nextLine();

        System.out.print("\t Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("\t Apellido: ");
        String apellido = sc.nextLine();

        System.out.print("\t Genero (M/F): ");
        String genero = sc.nextLine();

        System.out.print("\t Fecha Nacimiento (dd/mm/aaaa): ");
        String fNac = sc.nextLine();

        System.out.print("\t Fecha Ingreso (dd/mm/aaaa): ");
        String fIngreso = sc.nextLine();

        boolean registrado = false;

        if (tipo == 1) {
            System.out.print("\t Salario Mensual: S/ ");
            double salario = sc.nextDouble();
            sc.nextLine();
            registrado = GestorPersonal.registrarContratado(dni, nombre, apellido, genero, fNac, fIngreso, salario);
        } else {
            registrado = GestorPersonal.registrarDestajo(dni, nombre, apellido, genero, fNac, fIngreso);
        }
        if (registrado) {
            System.out.println("\n\t Empleado registrado correctamente.");
        } else {
            System.out.println("\n\t Error: Verifique que el DNI no este duplicado y sean 8 digitos, sea mayor de edad, genero masculino(m) o femenino(f)," +
                    "\n\tel salario sea positivo y las fechas estén en el formato requerido.");
        }
    }

    //Funcion 02

    public static void registrarIncidencia() {
        if (GestorPersonal.hayEmpleados()) {
            System.out.println("\n\t------------- REGISTRO DE FALTAS / TARDANZAS ---------------");
            System.out.print("\n\t Ingrese DNI del empleado: ");
            String dni = sc.nextLine();

            System.out.println("\t Tipo de incidencia:");
            System.out.println("\t 1. Falta (Descuento de 1 dia)");
            System.out.println("\t 2. Tardanza (Descuento de medio dia)");
            System.out.print("\t Opcion: ");
            int opc = sc.nextInt();
            sc.nextLine();

            String cadena = ""; //inicializamos el valor de la variable cadena
            if (opc == 1) {
                cadena = "FALTA";
            } else if (opc == 2) {
                cadena = "TARDANZA";
            } else {
                cadena = "INVALIDO";
            }

            if (cadena.equals("INVALIDO")) {
                System.out.println("\n\t Error: Opcion no valida.");
            } else {
                if (GestorPersonal.registrarIncidencia(dni, cadena)) {
                    System.out.println("\n\t Incidencia registrada correctamente.");
                } else {
                    System.out.println("\n\t Error: Empleado no encontrado con ese DNI.");
                }
            }
        }
        else
            System.out.println("\n\tError : Aun no se han registrado empleados");
    }

    //Funcion 03

    public static void registrarVenta() {
        if (GestorPersonal.hayEmpleadosDestajo()) { //Validamos que haya al menos un empleado registrado
            System.out.println("\n\t------------- REGISTRO DE VENTA (SOLO DESTAJO) ---------------");
            System.out.print("\n\t Ingrese DNI del vendedor: ");
            String dni = sc.nextLine();

            System.out.print("\t Fecha de Venta (dd/mm/aaaa): ");
            String fecha = sc.nextLine();

            System.out.print("\t Nombre del Cliente: ");
            String cliente = sc.nextLine();

            System.out.print("\t Monto de Venta: S/ ");
            double monto = sc.nextDouble();
            sc.nextLine();

            boolean isSold = GestorPersonal.registrarVenta(dni, fecha, cliente, monto); //valor booleano esta vendido o no

            if (isSold) {
                System.out.println("\n\t Venta registrada correctamente.");
            } else {
                System.out.println("\n\t Error: Empleado no encontrado, no es a Destajo, monto invalido o fecha incorrecta");
            }
        }
        else
            System.out.println("\n\tError:  Aun no se han registrado empleados a destajo");
    }

    //Funcion 4

    public static void listarContratados() {
        System.out.println("\n\t------------- LISTA DE EMPLEADOS CONTRATADOS ---------------");
        ArrayList<EmpleadoContratado> lista = GestorPersonal.listarContratados(); //Arreglo dinamico que maneja los empleados contratados

        if (lista.isEmpty()) {
            System.out.println("\t No hay empleados contratados registrados.");
        } else {
            for (EmpleadoContratado e : lista) {
                System.out.println("\t " + e.toString());
                
                System.out.printf("\t >> SUELDO NETO A RECIBIR: S/%.2f\n", e.calcularSueldoNeto());
                System.out.println("\t ------------------------------------------------");
            }
        }
    }

    // Funcion 05

    public static void listarDestajo() {
        System.out.println("\n\t------------- LISTA DE EMPLEADOS A DESTAJO ---------------");
        ArrayList<EmpleadoDestajo> lista = GestorPersonal.listarDestajo(); //Arreglo dinamico que maneja los empleados a destajo

        if (lista.isEmpty()) {
            System.out.println("\t No hay empleados a destajo registrados.");
        } else {
            for (EmpleadoDestajo e : lista) {
                System.out.println("\t " + e.toString());
                
                System.out.printf("\t >> COMISIONES: S/ %.2f\n", e.calcularComision());
                System.out.printf("\t >> SUELDO NETO A RECIBIR: S/ %.2f\n", e.calcularSueldoNeto());
                System.out.println("\t ------------------------------------------------");
            }
        }
    }

    //Funcion 06

    public static void eliminarEmpleado(){
        String dni;
        System.out.println("\n\t------------DESPEDIR EMPLEADO ---------------");
        if (GestorPersonal.hayEmpleados()) {
            System.out.print("\n\t Ingrese el DNI del empleado a despedir: ");
            dni = sc.nextLine();
            int a = GestorPersonal.eliminarEmpleado(dni);

            if (a == -1)
                System.out.println("\n\tNo se encontraron empleados con ese DNI");

            if (a == 0)
                System.out.println("\n\tEmpleado despedido exitosamente");

            if (a==1)
                System.out.println("Error: El DNI debe contener 8 digitos, intente otra vez");
        }
        else
            System.out.println("Error: Aun no se han registrado empleados");
    }

    // Funcion 07

    public static void buscarVentasPorDni() {

            System.out.println("\n\t------------- CONSULTA DE CLIENTES POR EMPLEADO ---------------");
            System.out.print("\n\t Ingrese DNI a consultar: ");
            String dni = sc.nextLine();

            List<Venta> ventas = GestorPersonal.obtenerVentasPorDni(dni); //Arreglo dinamico que maneja las ventas

            if (ventas == null) {
                System.out.println("\n\t Error: Empleado no encontrado o no Registrado.");
            } else if (ventas.isEmpty()) {
                System.out.println("\n\t El empleado existe pero aun no tiene ventas registradas.");
            } else {
                System.out.println("\n\t --- HISTORIAL DE VENTAS ---");
                for (Venta v : ventas) {
                    System.out.println("\t " + v.toString());
                }
            }
        }

    // --- MENÚ PRINCIPAL ---

    public static int menu() {
        int opc;
        do {
            System.out.print("\n\t========= SISTEMA DE PERSONAL XYZ =========");
            System.out.print("\n\t 1. Registrar Empleado (Contratado/Destajo)");
            System.out.print("\n\t 2. Registrar Falta o Tardanza");
            System.out.print("\n\t 3. Registrar Venta (Solo Destajo)");
            System.out.print("\n\t 4. Listar Contratados (Ver Sueldos)");
            System.out.print("\n\t 5. Listar Destajo (Ver Sueldos)");
            System.out.print("\n\t 6. Eliminar empleado por DNI");
            System.out.print("\n\t 7. Ver Clientes de un Empleado (Por DNI)");
            System.out.print("\n\t 8. Salir");
            System.out.print("\n\t Seleccione una opcion (1-8): ");
            opc = sc.nextInt();
            sc.nextLine();

            if (opc < 1 || opc > 8)
                System.out.println("\n\t Opcion no valida, intente nuevamente.");
        } while (opc < 1 || opc > 8);
        return opc;
    }

    public static void main(String[] args) {
        int opcion;
        do {
            opcion = menu();
            switch (opcion) {
                case 1: registrarEmpleado(); break;
                case 2: registrarIncidencia(); break;
                case 3: registrarVenta(); break;
                case 4: listarContratados(); break;
                case 5: listarDestajo(); break;
                case 6: eliminarEmpleado(); break;
                case 7: buscarVentasPorDni(); break;
                case 8: System.out.print("\n\t Gracias por usar el sistema."); break;
            }
        } while (opcion != 8);
    }
}