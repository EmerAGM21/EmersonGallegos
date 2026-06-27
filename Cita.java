// Clase que representa una cita medica.
// Cada cita tiene un paciente, fecha, hora, motivo y estado.
public class Cita {
    private Paciente paciente;
    private String fecha;
    private String hora;
    private String motivo;
    private boolean confirmada;

    // Constructor para llenar los datos de la cita desde el inicio.
    public Cita(Paciente paciente, String fecha, String hora, String motivo) {
        this.paciente = paciente;
        this.fecha = fecha;
        this.hora = hora;
        this.motivo = motivo;
        this.confirmada = false; // Al principio la cita queda sin confirmar.
    }

    // Método para confirmar la cita.
    public void confirmarCita() {
        confirmada = true;
        System.out.println("La cita de " + paciente.getNombre() + " fue confirmada.");
    }

    // Método para cambiar la fecha y la hora de una cita.
    public void reprogramar(String nuevaFecha, String nuevaHora) {
        fecha = nuevaFecha;
        hora = nuevaHora;
        System.out.println("La cita fue reprogramada correctamente.");
    }

    // Muestra toda la información de la cita.
    public void mostrarCita() {
        System.out.println("------------------------------");
        paciente.mostrarDatos();
        System.out.println("Fecha: " + fecha);
        System.out.println("Hora: " + hora);
        System.out.println("Motivo: " + motivo);
        System.out.println("Confirmada: " + (confirmada ? "Si" : "No"));
    }

    // Sirve para comparar el nombre del paciente al buscar una cita.
    public String getNombrePaciente() {
        return paciente.getNombre();
    }
}
