package inscripcionCursado.eventos;
import des.ContadoresEstadisticos;
import des.EstadoDelSistema;
import des.Evento;
import des.LibreriaDeRutinas;
import des.ListaDeEventos;
import inscripcionCursado.Alumno;
import inscripcionCursado.ContadoresEstadisticosEsp;
import inscripcionCursado.EstadoDelSistemaEsp;
import inscripcionCursado.LibreriaRutinasEsp;
import inscripcionCursado.Parametros;

/**
 * Rutina de evento "Intenta inscripción online" (MD - Alumno).
 * Secundarios: "Se inscribe online", "Decide reintentar" (programa este evento en t2)
 * o "Decide ir a Alumnado" (programa "Llega a Alumnado" en t3).
 */
public class IntentaInscripcionOnline extends Evento {
    private final Alumno alumno;

    public IntentaInscripcionOnline(double saltoDeTiempo, Alumno alumno) {
        super(saltoDeTiempo);
        this.alumno = alumno;
    }

    @Override
    public void rutinaDeEvento(EstadoDelSistema modelo, ContadoresEstadisticos contadores,
            ListaDeEventos eventos, LibreriaDeRutinas libreria) {

        EstadoDelSistemaEsp modeloEsp = (EstadoDelSistemaEsp) modelo;
        LibreriaRutinasEsp libreriaEsp = (LibreriaRutinasEsp) libreria;
        ContadoresEstadisticosEsp contadoresEsp = (ContadoresEstadisticosEsp) contadores;
        double t = getTiempoDeOcurrencia();

        if (modeloEsp.getServidorOnline().estaDisponible()) {
            //se inscribe online
            alumno.inscribir(t);
            contadoresEsp.registrarInscripcion(alumno.tiempoHastaQuedarInscripto(), t < Parametros.FIN_DIA_1);
            contadoresEsp.registrarInscripcionSysacad();
        } else if (libreriaEsp.decideReintentar()) {
            eventos.agregar(new IntentaInscripcionOnline(libreriaEsp.tiempoEntreReintentos(), alumno)); // t2
        } else {
            //decide ir a alumnado
            double llegada = libreriaEsp.momentoLlegadaAlumnado(t, alumno.getTipoAlumno(), modeloEsp.getAlumnado());
            eventos.agregar(new LlegaAAlumnado(llegada - t, alumno)); // t3
        }
    }
}
