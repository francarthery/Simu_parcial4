package inscripcionCursado.eventos;
import des.ContadoresEstadisticos;
import des.EstadoDelSistema;
import des.Evento;
import des.LibreriaDeRutinas;
import des.ListaDeEventos;

/**
 * Rutina de evento "Termina la franja" (MD - Alumnado).
 * Secundarios: "Comienza el cierre" si quedan alumnos en la cola o siendo atendidos,
 * o "Cierra" si no queda nadie. Se programa "Abre" en t8.
 */
public class TerminaLaFranja extends Evento {

    public TerminaLaFranja(double saltoDeTiempo) {
        super(saltoDeTiempo);
    }

    @Override
    public void rutinaDeEvento(EstadoDelSistema modelo, ContadoresEstadisticos contadores,
            ListaDeEventos eventos, LibreriaDeRutinas libreria) {
        // TODO
    }
}
