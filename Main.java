import java.util.Scanner;

/**
 * Clase principal que arranca la aplicación y ofrece un menú
 * para seleccionar entre operaciones de `Estudiante` o `Docente`.
 */
public class Main {
    /** Scanner utilizado para leer la opción del usuario en el menú principal. */
    private static Scanner scanner = new Scanner(System.in);

    /** Instancia de estudiante utilizada por la aplicación. */
    private static Estudiante estudiante;

    /** Instancia de docente utilizada por la aplicación. */
    private static Docente docente;

    public static void main(String[] args) {
        // Inicializar objetos con valores por defecto
        estudiante = new Estudiante("", "", 0, "", "", 0.0, 0.0, 0.0, 0.0, 0.0);
        docente = new Docente("", "", 0, "", "");

        // Mostrar el menú principal
        menuOpciones();
    }

    /**
     * Muestra el menú principal y delega en la clase correspondiente.
     */
    public static void menuOpciones() {
        System.out.println("Seleccione una opcion:");
        System.out.println("1. Estudiante");
        System.out.println("2. Docente");
        System.out.print("Ingrese su opcion: ");
        int opcion = scanner.nextInt();

        switch (opcion) {
            case 1:
                estudiante.menuOpciones();
                break;
            case 2:
                docente.menuOpciones();
                break;
            default:
                System.out.println("Opcion invalida");
        }

        // Cerrar scanner antes de salir
        scanner.close();
    }
}