import java.util.ArrayList;

// Esta clase funciona como una agenda donde se guardan varias citas.
public class Agenda {
    private ArrayList<Cita> citas;

    // Constructor de la agenda. Aquí se crea la lista vacía.
    public Agenda() {
        citas = new ArrayList<>();
    }

    // Agrega una cita a la lista.
    public void agregarCita(Cita cita) {
        citas.add(cita);
        System.out.println("Cita agregada a la agenda.");
    }

    // Busca la primera cita que coincida con el nombre del paciente.
    public Cita buscarCitaPorPaciente(String nombrePaciente) {
        for (Cita cita : citas) {
            if (cita.getNombrePaciente().equalsIgnoreCase(nombrePaciente)) {
                return cita;
            }
        }
        return null;
    }

    // Muestra todas las citas guardadas.
    public void mostrarAgenda() {
        System.out.println("\n=== AGENDA DE CITAS MEDICAS ===");
        if (citas.isEmpty()) {
            System.out.println("No hay citas registradas.");
        } else {
            for (Cita cita : citas) {
                cita.mostrarCita();
            }
        }
    }

    // Cuenta cuántas citas hay registradas.
    public int contarCitas() {
        return citas.size();
    }
}
