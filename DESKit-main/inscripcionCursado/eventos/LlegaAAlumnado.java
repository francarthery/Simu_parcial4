package inscripcionCursado.eventos;
import des.ContadoresEstadisticos;
import des.EstadoDelSistema;
import des.Evento;
import des.LibreriaDeRutinas;
import des.ListaDeEventos;
import inscripcionCursado.Alumnado;
import inscripcionCursado.Alumno;
import inscripcionCursado.ContadoresEstadisticosEsp;
import inscripcionCursado.EstadoDelSistemaEsp;
import inscripcionCursado.LibreriaRutinasEsp;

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

        EstadoDelSistemaEsp modeloEsp = (EstadoDelSistemaEsp) modelo;
        LibreriaRutinasEsp libreriaEsp = (LibreriaRutinasEsp) libreria;
        ContadoresEstadisticosEsp contadoresEsp = (ContadoresEstadisticosEsp) contadores;
        double t = getTiempoDeOcurrencia();
        Alumnado alumnado = modeloEsp.getAlumnado();

        alumno.llegarAAlumnado(t);

        if (alumnado.hayEmpleadosLibres()) {
            //inicio de atención
            alumnado.ocuparEmpleado();
            alumno.iniciarAtencion(t);
            contadoresEsp.registrarInicioAtencion(alumno.tiempoDeEsperaEnCola());
            eventos.agregar(new FinDeAtencion(libreriaEsp.tiempoAtencionAlumnado(), alumno)); // t4
        } else {
            //inicio de espera = incorpora un alumno a la cola
            modeloEsp.getCola().encolar(alumno, t);
        }
    }
}
