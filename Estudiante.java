/**
 * Representa a un estudiante, extiende {@link Persona} añadiendo
 * información académica y notas.
 */
public class Estudiante extends Persona {
    /** Correo electrónico del estudiante. */
    private String correo;

    /** Semestre actual. */
    private String semestre;

    /** Notas parciales y final. */
    private double notaDeberes;
    private double notaExamen;
    private double notaProyecto;
    private double notaPrueba;
    private double notaFinal;

    /**
     * Constructor que inicializa todos los campos relevantes.
     */
    public Estudiante(String nombre, String carrera,int opcion,String correo, String semestre, double notaDeberes, double notaExamen, double notaProyecto, double notaPrueba, double notaFinal) {
        super(nombre, carrera, opcion);
        this.correo = correo;
        this.semestre = semestre;
        this.notaDeberes = notaDeberes;
        this.notaExamen = notaExamen;
        this.notaProyecto = notaProyecto;
        this.notaPrueba = notaPrueba;
        this.notaFinal = notaFinal;

    }

    public double getNotaDeberes() {
        return notaDeberes;
    }

    public double getNotaExamen() {
        return notaExamen;
    }

    public double getNotaProyecto() {
        return notaProyecto;
    }

    public double getNotaPrueba() {
        return notaPrueba;
    }

    public double getNotaFinal() {
        return notaFinal;
    }

    public String getCorreo() {
        return correo;
    }

    public String getSemestre() {
        return semestre;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setSemestre(String semestre) {
        this.semestre = semestre;
    }

    public void setNotaDeberes(double notaDeberes) {
        this.notaDeberes = notaDeberes;
    }

    public void setNotaExamen(double notaExamen) {
        this.notaExamen = notaExamen;
    }

    public void setNotaProyecto(double notaProyecto) {
        this.notaProyecto = notaProyecto;
    }

    public void setNotaPrueba(double notaPrueba) {
        this.notaPrueba = notaPrueba;
    }

    public void setNotaFinal(double notaFinal) {
        this.notaFinal = notaFinal;
    }

    /**
     * Pide por consola los datos específicos del estudiante y calcula
     * la nota final como promedio de las notas ingresadas.
     */
    @Override
    public void pedirDatos(){
         System.out.println("--- Ingrese los datos del estudiante ---");
        System.out.print("Ingrese su nombre: ");
        String nombre = scanner.nextLine();
         setNombre(nombre);
        System.out.print("Ingrese su correo: ");
        String correo = scanner.nextLine();
        setCorreo(correo);
        System.out.print("Ingrese su semestre: ");
        String semestre = scanner.nextLine();
        setSemestre(semestre);
        System.out.print("Ingrese la nota de deberes: ");
        double notaDeberes = scanner.nextDouble();
        setNotaDeberes(notaDeberes);
        System.out.print("Ingrese la nota de examen: ");
        double notaExamen = scanner.nextDouble();
        setNotaExamen(notaExamen);
        System.out.print("Ingrese la nota de proyecto: ");
        double notaProyecto = scanner.nextDouble();
        setNotaProyecto(notaProyecto);
        System.out.print("Ingrese la nota de prueba: ");
        double notaPrueba = scanner.nextDouble();
        setNotaPrueba(notaPrueba);
        double notaFinal = (notaDeberes + notaExamen + notaProyecto + notaPrueba) / 4;
        setNotaFinal(notaFinal);
    }

    /**
     * Menú específico para estudiantes: verificar datos, mostrar
     * datos, calcular nota final o salir.
     */
    public void menuOpciones(){
        System.out.println("Seleccione una opcion:");
        System.out.println("1. Verificar datos");
        System.out.println("2. Mostrar datos");
        System.out.println("3. Calcular nota final");
        System.out.println("4. Salir");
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
                System.out.println("Correo: " + getCorreo());
                System.out.println("Semestre: " + getSemestre());
                System.out.println("Nota Final: " + getNotaFinal());
                break;
            case 3:
                System.out.println("La nota final es: " + getNotaFinal());
                break;
            case 4:
                System.out.println("Saliendo...");
                break;
            default:
                System.out.println("Opcion invalida");
        }
    }
}
