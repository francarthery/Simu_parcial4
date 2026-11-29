package inscripcionCursado.eventos;
import des.ContadoresEstadisticos;
import des.EstadoDelSistema;
import des.Evento;
import des.LibreriaDeRutinas;
import des.ListaDeEventos;
import inscripcionCursado.Alumno;
import inscripcionCursado.TipoAlumno;
import inscripcionCursado.EstadoDelSistemaEsp;
import inscripcionCursado.LibreriaRutinasEsp;

/**
 * Evento técnico inicial (no figura en el MD). Ocurre en t = 0 y programa el primer evento
 * de cada cadena: el primer arribo de 1er año, el primer arribo de años superiores,
 * la primera falla del servidor y la primera apertura de Alumnado.
 * Es el evento inicial de configuracion.xml.
 */
public class InicioSimulacion extends Evento {

    public InicioSimulacion(double saltoDeTiempo) {
        super(saltoDeTiempo);
    }

    @Override
    public void rutinaDeEvento(EstadoDelSistema modelo, ContadoresEstadisticos contadores,
            ListaDeEventos eventos, LibreriaDeRutinas libreria) {
        // TODO
        EstadoDelSistemaEsp modeloEsp = (EstadoDelSistemaEsp) modelo;
        LibreriaRutinasEsp libreriaEsp = (LibreriaRutinasEsp) libreria;
        Double t = getTiempoDeOcurrencia();

        eventos.agregar(new InicioEntradaAlSistema(libreriaEsp.tiempoEntreArribosPrimero(), TipoAlumno.PRIMERO));
        eventos.agregar(new InicioEntradaAlSistema(libreriaEsp.tiempoEntreArribosSuperiores(t), TipoAlumno.REGULAR));
        eventos.agregar(new OcurreUnaFalla(libreriaEsp.tiempoEntreFallas(t)));
        eventos.agregar(new Abre(modeloEsp.getAlumnado().proximaApertura(t)));
        System.out.println("Primeros eventos programados");
    }
}
