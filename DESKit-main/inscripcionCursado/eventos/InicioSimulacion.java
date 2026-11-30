package inscripcionCursado.eventos;
import des.ContadoresEstadisticos;
import des.EstadoDelSistema;
import des.Evento;
import des.LibreriaDeRutinas;
import des.ListaDeEventos;
import inscripcionCursado.TipoAlumno;
import inscripcionCursado.EstadoDelSistemaEsp;
import inscripcionCursado.LibreriaRutinasEsp;
import inscripcionCursado.Parametros;

/**
 * Evento técnico inicial (no figura en el MD). Ocurre en t = 0 y programa el primer evento
 * de cada cadena: el primer arribo de 1er año, el primer arribo de años superiores,
 * la primera falla del servidor y la primera apertura de Alumnado. También programa el fin de la simulación.
 * Es el evento inicial de configuracion.xml.
 */
public class InicioSimulacion extends Evento {

    public InicioSimulacion(double saltoDeTiempo) {
        super(saltoDeTiempo);
    }

    @Override
    public void rutinaDeEvento(EstadoDelSistema modelo, ContadoresEstadisticos contadores,
            ListaDeEventos eventos, LibreriaDeRutinas libreria) {
        EstadoDelSistemaEsp modeloEsp = (EstadoDelSistemaEsp) modelo;
        LibreriaRutinasEsp libreriaEsp = (LibreriaRutinasEsp) libreria;
        double t = getTiempoDeOcurrencia();

        //el primer alumno de cada tipo llega a las 8:00 (como en SIMIO, Time Offset = 0)
        eventos.agregar(new InicioEntradaAlSistema(0, TipoAlumno.PRIMERO));
        eventos.agregar(new InicioEntradaAlSistema(0, TipoAlumno.REGULAR));
        eventos.agregar(new OcurreUnaFalla(libreriaEsp.tiempoEntreFallas(t)));
        eventos.agregar(new Abre(modeloEsp.getAlumnado().proximaApertura(t) - t));
        eventos.agregar(new FinSimulacion(Parametros.FIN_SIMULACION - t));
        System.out.println("Primeros eventos programados");
    }
}
