package entidades;

/**
 * Clase padre abstracta que representa los datos de una persona.
 *
 * @author Armando
 */
public abstract class Persona {
    private String dni;            
    private String nombre;           
    private String apellido;        
    private String genero;           
    private String fechaNacimiento; 

    /**
     * Constructor vacío
     */
    public Persona() {
    }

    /**
     * Constructor con parámetros.
     * @param dni Documento de identidad
     * @param nombre Nombre 
     * @param apellido Apellidos completos
     * @param genero Género de la persona
     * @param fechaNacimiento Fecha en formato texto
     */
    public Persona(String dni, String nombre, String apellido, String genero, String fechaNacimiento) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.genero = genero;
        this.fechaNacimiento = fechaNacimiento;
    }

   

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(String fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    /**
     * Método toString para facilitar la impresión de datos básicos.
     */
    @Override
    public String toString() {
      
        return apellido + ", " + nombre + " (DNI: " + dni + ")";
    }
}