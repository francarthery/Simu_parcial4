package inscripcionCursado.eventos;
import des.ContadoresEstadisticos;
import des.EstadoDelSistema;
import des.Evento;
import des.LibreriaDeRutinas;
import des.ListaDeEventos;
import inscripcionCursado.ContadoresEstadisticosEsp;
import inscripcionCursado.EstadoDelSistemaEsp;

/**
 * Evento técnico final (no figura en el MD). Ocurre a la medianoche del día 5, cuando termina
 * la simulación, y cierra las mediciones: pasa a los contadores el tiempo con el servidor caído
 * (contando la caída en curso) y el área de la cola hasta ese momento.
 */
public class FinSimulacion extends Evento {

    public FinSimulacion(double saltoDeTiempo) {
        super(saltoDeTiempo);
    }

    @Override
    public void rutinaDeEvento(EstadoDelSistema modelo, ContadoresEstadisticos contadores,
            ListaDeEventos eventos, LibreriaDeRutinas libreria) {

        EstadoDelSistemaEsp modeloEsp = (EstadoDelSistemaEsp) modelo;
        ContadoresEstadisticosEsp contadoresEsp = (ContadoresEstadisticosEsp) contadores;
        double t = getTiempoDeOcurrencia();

        contadoresEsp.cerrarMediciones(modeloEsp.getServidorOnline(), modeloEsp.getCola(), t);
    }
}
