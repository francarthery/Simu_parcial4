package inscripcionCursado.eventos;
import des.ContadoresEstadisticos;
import des.EstadoDelSistema;
import des.Evento;
import des.LibreriaDeRutinas;
import des.ListaDeEventos;
import inscripcionCursado.EstadoDelSistemaEsp;
import inscripcionCursado.LibreriaRutinasEsp;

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
        
        EstadoDelSistemaEsp modeloEsp = (EstadoDelSistemaEsp) modelo;
        LibreriaRutinasEsp libreriaEsp = (LibreriaRutinasEsp) libreria;
        double t = getTiempoDeOcurrencia();

        modeloEsp.getServidorOnline().caer(t);
        eventos.agregar(new TerminaReparacion(libreriaEsp.tiempoReparacion()));
    }
}
