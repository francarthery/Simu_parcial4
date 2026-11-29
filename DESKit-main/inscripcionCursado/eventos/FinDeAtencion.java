package inscripcionCursado.eventos;
import des.ContadoresEstadisticos;
import des.EstadoDelSistema;
import des.Evento;
import des.LibreriaDeRutinas;
import des.ListaDeEventos;
import inscripcionCursado.Alumno;

/**
 * Rutina de evento "Fin de atención" (MD - Alumno). Absorbe a "Finaliza la remoción de un Alumno" (Cola)
 * y al "Inicio de atención" del siguiente alumno.
 * El alumno queda inscripto. Secundarios: "Remueve un Alumno (Cola)" si hay cola (el empleado pasa
 * directo al siguiente y se programa su "Fin de atención" en t4) o "Cierra (Alumnado)" si Alumnado
 * está cerrando, la cola está vacía y quedaron todos los empleados libres.
 */
public class FinDeAtencion extends Evento {
    private final Alumno alumno;

    public FinDeAtencion(double saltoDeTiempo, Alumno alumno) {
        super(saltoDeTiempo);
        this.alumno = alumno;
    }

    @Override
    public void rutinaDeEvento(EstadoDelSistema modelo, ContadoresEstadisticos contadores,
            ListaDeEventos eventos, LibreriaDeRutinas libreria) {
        // TODO
    }
}
