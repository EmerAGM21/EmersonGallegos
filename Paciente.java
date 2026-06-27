// Esta clase guarda los datos de un paciente.
// No puse demasiadas cosas para que el programa quede sencillo.
public class Paciente {
    private String nombre;
    private int edad;
    private String telefono;

    // Constructor para crear un paciente con sus datos básicos.
    public Paciente(String nombre, int edad, String telefono) {
        this.nombre = nombre;
        this.edad = edad;
        this.telefono = telefono;
    }

    // Este método muestra los datos del paciente en pantalla.
    public void mostrarDatos() {
        System.out.println("Paciente: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println("Telefono: " + telefono);
    }

    // Getter usado para buscar pacientes por nombre.
    public String getNombre() {
        return nombre;
    }
}
