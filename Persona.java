import java.util.Scanner;

/**
 * Clase abstracta base que representa una persona general.
 * Contiene campos comunes a `Estudiante` y `Docente` y métodos
 * para pedir datos por consola y mostrar un menú básico.
 *
 * Notas:
 * - Usa un `Scanner` para entrada por consola. Debido a cómo funciona
 *   `Scanner` con `nextInt()` y `nextLine()` algunas subclases manejan
 *   correctamente el consumo del salto de línea.
 */
public abstract class Persona {
    /** Scanner compartido para entrada por consola (no estático). */
    Scanner scanner = new Scanner(System.in);

    /** Nombre de la persona. */
    private String nombre;

    /** Carrera o área asociada (puede ser la carrera del estudiante o la
     *  carrera en la que el docente imparte clases). */
    private String carrera;

    /** Opción seleccionada en menús (valor temporal). */
    private int opcion;

    /**
     * Constructor principal.
     *
     * @param nombre nombre inicial
     * @param carrera carrera o área
     * @param opcion opción inicial
     */
    public Persona(String nombre, String carrera, int opcion) {
        this.nombre = nombre;
        this.carrera = carrera;
        this.opcion = opcion;
    }

    /** @return el nombre actual */
    public String getNombre() {
        return nombre;
    }

    /** @return la opción seleccionada */
    public int getOpcion() {
        return opcion;
    }

    /** @return la carrera asociada */
    public String getCarrera() {
        return carrera;
    }

    /** Establece el nombre. */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /** Establece la carrera. */
    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    /** Establece la opción. */
    public void setOpcion(int opcion) {
        this.opcion = opcion;
    }

    /**
     * Pide por consola los datos básicos (nombre y carrera).
     * Las subclases pueden sobrescribir este método para pedir campos
     * adicionales.
     */
    public void pedirDatos(){
        System.out.print("Ingrese su nombre: ");
        String nombre = scanner.nextLine();
        setNombre(nombre);
        System.out.print("Ingrese su carrera: ");
        String carrera = scanner.nextLine();
        setCarrera(carrera);
    }

    /**
     * Muestra un menú básico para la persona. Las subclases pueden
     * sobrescribir y ampliar las opciones.
     */
    public void menuOpciones(){
        System.out.println("Seleccione una opcion:");
        System.out.println("1. Verificar datos");
        System.out.println("2. Salir");
        System.out.print("Ingrese su opcion: ");    
        int opcion = scanner.nextInt();
        setOpcion(opcion);
        switch (opcion) {
            case 1:
                pedirDatos();
                break;
            case 2:
                System.out.println("Saliendo...");
                break;
            default:
                System.out.println("Opcion invalida");
        }
    }
}
