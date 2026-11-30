package inscripcionCursado.eventos;
import des.ContadoresEstadisticos;
import des.EstadoDelSistema;
import des.Evento;
import des.LibreriaDeRutinas;
import des.ListaDeEventos;
import inscripcionCursado.Alumnado;
import inscripcionCursado.EstadoDelSistemaEsp;
import inscripcionCursado.Parametros;

/**
 * Rutina de evento "Termina la franja" (MD - Alumnado).
 * Secundarios: "Comienza el cierre" si quedan alumnos en la cola o siendo atendidos,
 * o "Cierra" si no queda nadie. Se programa "Abre" en t8.
 * Si era la última franja de la simulación, no se programa otra apertura.
 */
public class TerminaLaFranja extends Evento {

    public TerminaLaFranja(double saltoDeTiempo) {
        super(saltoDeTiempo);
    }

    @Override
    public void rutinaDeEvento(EstadoDelSistema modelo, ContadoresEstadisticos contadores,
            ListaDeEventos eventos, LibreriaDeRutinas libreria) {

        EstadoDelSistemaEsp modeloEsp = (EstadoDelSistemaEsp) modelo;
        double t = getTiempoDeOcurrencia();
        Alumnado alumnado = modeloEsp.getAlumnado();

        if (modeloEsp.getCola().estaVacia() && alumnado.todosLosEmpleadosLibres()) {
            alumnado.cerrar();
        } else {
            //comienza el cierre: se atiende a los que ya están en la fila
            alumnado.comenzarCierre();
        }

        double proximaApertura = alumnado.proximaApertura(t);
        if (proximaApertura < Parametros.FIN_SIMULACION) {
            eventos.agregar(new Abre(proximaApertura - t)); // t8
        }
        //si era la última franja de la simulación no se programa otra apertura
    }
}
