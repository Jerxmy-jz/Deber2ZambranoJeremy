/**
 * Representa a un docente (profesor) y extiende {@link Persona} con
 * información sobre departamento y asignatura.
 */
public class Docente extends Persona {
    /** Departamento del docente (ej. Ciencias, Matemáticas, etc.). */
    private String departamento;

    /** Asignatura que imparte. */
    private String asignatura;


    public Docente(String nombre, String carrera, int opcion, String departamento, String asignatura) {
        super(nombre, carrera, opcion);
        this.departamento = departamento;
        this.asignatura = asignatura;
    }

    public String getDepartamento() {
        return departamento;
    }

    public String getAsignatura() {
        return asignatura;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public void setAsignatura(String asignatura) {
        this.asignatura = asignatura;
    }


    @Override
    public void pedirDatos() {
        System.out.println("--- Ingrese los datos del Docente ---");
        System.out.print("Ingrese su nombre: ");
        String nombre = scanner.nextLine();
         setNombre(nombre);
        System.out.print("Ingrese la carrera a la que imparte clases: ");
        String carrera = scanner.nextLine();
        setCarrera(carrera);
        System.out.print("Ingrese su departamento: ");
        String departamento = scanner.nextLine();
        setDepartamento(departamento);
        System.out.print("Ingrese su asignatura: ");
        String asignatura = scanner.nextLine(); 
        setAsignatura(asignatura);
    
    }

    /**
     * Menú del docente: verificar datos, mostrar datos o salir.
     */
    public void menuOpciones() {
        System.out.println("Seleccione una opcion:");
        System.out.println("1. Verificar datos");
        System.out.println("2. Mostrar datos");
        System.out.println("3. Salir");
        System.out.print("Ingrese su opcion: ");
        int opcion = scanner.nextInt();
        setOpcion(opcion);
        switch (opcion) {
            case 1:
                this.pedirDatos();
                break;
            case 2:
                System.out.println("Mostrando datos...");
                System.out.println("Nombre: " + getNombre());
                System.out.println("Carrera: " + getCarrera());
                System.out.println("Departamento: " + getDepartamento());
                System.out.println("Asignatura: " + getAsignatura());
                break;
            case 3:
                System.out.println("Saliendo...");
                break;
            default:
                System.out.println("Opcion invalida");
        }
    }
}
