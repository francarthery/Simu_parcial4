package inscripcionCursado.eventos;
import des.ContadoresEstadisticos;
import des.EstadoDelSistema;
import des.Evento;
import des.LibreriaDeRutinas;
import des.ListaDeEventos;

/**
 * Rutina de evento "Termina la reparación" (MD - Servidor Online).
 * El servidor vuelve a funcionar, se acumula el tiempo caído y se programa "Ocurre una falla" en t6.
 */
public class TerminaReparacion extends Evento {

    public TerminaReparacion(double saltoDeTiempo) {
        super(saltoDeTiempo);
    }

    @Override
    public void rutinaDeEvento(EstadoDelSistema modelo, ContadoresEstadisticos contadores,
            ListaDeEventos eventos, LibreriaDeRutinas libreria) {
        // TODO
    }
}
