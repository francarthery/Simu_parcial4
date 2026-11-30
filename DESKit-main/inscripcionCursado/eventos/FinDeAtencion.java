package inscripcionCursado.eventos;
import des.ContadoresEstadisticos;
import des.EstadoDelSistema;
import des.Evento;
import des.LibreriaDeRutinas;
import des.ListaDeEventos;
import inscripcionCursado.Alumnado;
import inscripcionCursado.Alumno;
import inscripcionCursado.Cola;
import inscripcionCursado.ContadoresEstadisticosEsp;
import inscripcionCursado.EstadoAlumnado;
import inscripcionCursado.EstadoDelSistemaEsp;
import inscripcionCursado.LibreriaRutinasEsp;
import inscripcionCursado.Parametros;

/**
 * Rutina de evento "Fin de atención" (MD - Alumno). Absorbe a "Finaliza la remoción de un Alumno" (Cola)
 * y al "Inicio de atención" del siguiente alumno.
 * El alumno queda inscripto. Secundarios: "Remueve un Alumno (Cola)" si hay cola (el empleado pasa
 * directo al siguiente y se programa su "Fin de atención" en t4) o "Cierra (Alumnado)" si Alumnado
 * está cerrando, la cola está vacía y quedaron todos los empleados libres.
 */
public class FinDeAtencion extends Evento {
    private final Alumno alumno;

    public FinDeAtencion(double saltoDeTiempo, Alumno alumno) {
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
        Cola cola = modeloEsp.getCola();

        alumno.inscribir(t);
        contadoresEsp.registrarInscripcion(alumno.tiempoHastaQuedarInscripto(), t < Parametros.FIN_DIA_1);
        contadoresEsp.registrarInscripcionAlumnado(alumno.getTipoAlumno());

        if (!cola.estaVacia()) {
            //remueve un alumno de la cola: el empleado pasa directo a atender al siguiente
            Alumno siguiente = cola.desencolar(t);
            siguiente.iniciarAtencion(t);
            contadoresEsp.registrarInicioAtencion(siguiente.tiempoDeEsperaEnCola());
            eventos.agregar(new FinDeAtencion(libreriaEsp.tiempoAtencionAlumnado(), siguiente)); // t4
        } else {
            alumnado.liberarEmpleado();
            if (alumnado.getEstado() == EstadoAlumnado.CERRANDO && alumnado.todosLosEmpleadosLibres()) {
                //cierra: era el último alumno que quedaba después del fin de la franja
                alumnado.cerrar();
            }
        }
    }
}
