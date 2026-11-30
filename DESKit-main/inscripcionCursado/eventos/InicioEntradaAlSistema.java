package inscripcionCursado.eventos;
import des.ContadoresEstadisticos;
import des.EstadoDelSistema;
import des.Evento;
import des.LibreriaDeRutinas;
import des.ListaDeEventos;
import inscripcionCursado.TipoAlumno;
import inscripcionCursado.EstadoDelSistemaEsp;
import inscripcionCursado.Alumno;
import inscripcionCursado.LibreriaRutinasEsp;
import inscripcionCursado.ContadoresEstadisticosEsp;
import inscripcionCursado.Parametros;

/**
 * Rutina de evento "Inicio entrada al sistema" (MD - Alumno). Absorbe a "Fin entrada al sistema".
 * Crea un alumno del tipo indicado y programa el próximo arribo del mismo tipo (t1).
 * 1er año: programa "Llega a Alumnado" (t3). Años superiores: hace el primer intento online.
 */
public class InicioEntradaAlSistema extends Evento {
    private final TipoAlumno tipo;

    public InicioEntradaAlSistema(double saltoDeTiempo, TipoAlumno tipo) {
        super(saltoDeTiempo);
        this.tipo = tipo;
    }

    @Override
    public void rutinaDeEvento(EstadoDelSistema modelo, ContadoresEstadisticos contadores,
            ListaDeEventos eventos, LibreriaDeRutinas libreria) {
        
        EstadoDelSistemaEsp modeloEsp = (EstadoDelSistemaEsp) modelo;
        LibreriaRutinasEsp libreriaEsp = (LibreriaRutinasEsp) libreria;
        ContadoresEstadisticosEsp contadoresEsp = (ContadoresEstadisticosEsp) contadores;
        double t = getTiempoDeOcurrencia();

        Alumno nuevoAlumno = new Alumno(tipo, t);
        contadoresEsp.registrarArribo(tipo);

        if (tipo == TipoAlumno.PRIMERO) {
            double llegada = libreriaEsp.momentoLlegadaAlumnado(t, tipo, modeloEsp.getAlumnado()); //proxima franja apertura
            eventos.agregar(new LlegaAAlumnado(llegada - t, nuevoAlumno)); // t3
        } else {
            eventos.agregar(new IntentaInscripcionOnline(0, nuevoAlumno));
        }

        //programa el próximo arribo del mismo tipo si todavía faltan alumnos de ese tipo
        int arribados;
        int total;
        if (tipo == TipoAlumno.PRIMERO) {
            arribados = contadoresEsp.getCantidadAlumnosArribadosPrimero();
            total = Parametros.CANT_ALUMNOS_PRIMERO;
        } else {
            arribados = contadoresEsp.getCantidadAlumnosArribadosSuperior();
            total = Parametros.CANT_ALUMNOS_SUPERIORES;
        }
        if (arribados < total) {
            eventos.agregar(new InicioEntradaAlSistema(libreriaEsp.tiempoEntreArribos(tipo, t), tipo)); // t1
        }
    }
}
