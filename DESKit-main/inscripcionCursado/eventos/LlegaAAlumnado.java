package inscripcionCursado.eventos;
import des.ContadoresEstadisticos;
import des.EstadoDelSistema;
import des.Evento;
import des.LibreriaDeRutinas;
import des.ListaDeEventos;
import inscripcionCursado.Alumno;

/**
 * Rutina de evento "Llega a Alumnado" (MD - Alumno). Absorbe a "Finaliza la incorporación de un Alumno" (Cola).
 * Secundarios: "Inicio de atención" si hay empleados libres (programa "Fin de atención" en t4)
 * o "Inicio de espera = Incorpora un Alumno (Cola)" si no los hay.
 */
public class LlegaAAlumnado extends Evento {
    private final Alumno alumno;

    public LlegaAAlumnado(double saltoDeTiempo, Alumno alumno) {
        super(saltoDeTiempo);
        this.alumno = alumno;
    }

    @Override
    public void rutinaDeEvento(EstadoDelSistema modelo, ContadoresEstadisticos contadores,
            ListaDeEventos eventos, LibreriaDeRutinas libreria) {
        // TODO
    }
}
