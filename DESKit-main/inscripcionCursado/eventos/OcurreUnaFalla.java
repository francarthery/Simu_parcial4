package inscripcionCursado.eventos;
import des.ContadoresEstadisticos;
import des.EstadoDelSistema;
import des.Evento;
import des.LibreriaDeRutinas;
import des.ListaDeEventos;

/**
 * Rutina de evento "Ocurre una falla" (MD - Servidor Online).
 * El servidor pasa a caído y se programa "Termina la reparación" en t5.
 */
public class OcurreUnaFalla extends Evento {

    public OcurreUnaFalla(double saltoDeTiempo) {
        super(saltoDeTiempo);
    }

    @Override
    public void rutinaDeEvento(EstadoDelSistema modelo, ContadoresEstadisticos contadores,
            ListaDeEventos eventos, LibreriaDeRutinas libreria) {
        // TODO
    }
}
