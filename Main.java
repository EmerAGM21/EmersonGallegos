// Programa principal para probar el gestor de citas medicas.
// La idea es practicar clases, objetos, constructores y métodos.
public class Main {
    public static void main(String[] args) {
        Agenda agenda = new Agenda();

        // Se crean algunos pacientes de ejemplo.
        Paciente paciente1 = new Paciente("Ana Lopez", 28, "8112345678");
        Paciente paciente2 = new Paciente("Carlos Ruiz", 35, "8187654321");
        Paciente paciente3 = new Paciente("Maria Torres", 42, "8199988877");

        // Se crean citas usando los pacientes anteriores.
        Cita cita1 = new Cita(paciente1, "12/07/2026", "10:00", "Consulta general");
        Cita cita2 = new Cita(paciente2, "12/07/2026", "11:30", "Dolor de cabeza");
        Cita cita3 = new Cita(paciente3, "13/07/2026", "09:00", "Revision medica");

        // Se agregan las citas a la agenda.
        agenda.agregarCita(cita1);
        agenda.agregarCita(cita2);
        agenda.agregarCita(cita3);

        // Se muestra la agenda al inicio.
        agenda.mostrarAgenda();

        // Se prueban algunos métodos de la clase Cita.
        cita1.confirmarCita();
        cita2.reprogramar("14/07/2026", "12:00");

        // Se busca una cita por nombre del paciente.
        Cita citaEncontrada = agenda.buscarCitaPorPaciente("Carlos Ruiz");
        System.out.println("\n=== RESULTADO DE BUSQUEDA ===");
        if (citaEncontrada != null) {
            citaEncontrada.mostrarCita();
        } else {
            System.out.println("No se encontró la cita.");
        }

        // Se muestra el total de citas registradas.
        System.out.println("\nTotal de citas registradas: " + agenda.contarCitas());

        // Se muestra la agenda actualizada.
        agenda.mostrarAgenda();
    }
}
