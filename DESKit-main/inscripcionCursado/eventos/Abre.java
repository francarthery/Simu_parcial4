package inscripcionCursado.eventos;
import des.ContadoresEstadisticos;
import des.EstadoDelSistema;
import des.Evento;
import des.LibreriaDeRutinas;
import des.ListaDeEventos;
import inscripcionCursado.Alumnado;
import inscripcionCursado.EstadoDelSistemaEsp;

/**
 * Rutina de evento "Abre" (MD - Alumnado).
 * Alumnado pasa a abierto y se programa "Termina la franja" en t7.
 */
public class Abre extends Evento {

    public Abre(double saltoDeTiempo) {
        super(saltoDeTiempo);
    }

    @Override
    public void rutinaDeEvento(EstadoDelSistema modelo, ContadoresEstadisticos contadores,
            ListaDeEventos eventos, LibreriaDeRutinas libreria) {

        EstadoDelSistemaEsp modeloEsp = (EstadoDelSistemaEsp) modelo;
        double t = getTiempoDeOcurrencia();
        Alumnado alumnado = modeloEsp.getAlumnado();

        alumnado.abrir();
        eventos.agregar(new TerminaLaFranja(alumnado.finDeFranja(t) - t)); // t7
    }
}
