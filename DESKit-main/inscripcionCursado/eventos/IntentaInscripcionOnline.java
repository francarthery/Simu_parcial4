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
        // TODO: llamar a intentar(...)
    }

    /**
     * Lógica del intento online. La usan esta rutina (reintentos) e InicioEntradaAlSistema
     * (primer intento, que ocurre en el mismo instante en que el alumno entra al sistema).
     */
    static void intentar(Alumno alumno, double t, EstadoDelSistemaEsp modelo, ContadoresEstadisticosEsp contadores,
            ListaDeEventos eventos, LibreriaRutinasEsp libreria) {
        // TODO
    }
}
