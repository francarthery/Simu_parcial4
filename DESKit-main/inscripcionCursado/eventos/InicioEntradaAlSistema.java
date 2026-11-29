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
        Double t = getTiempoDeOcurrencia();

        Alumno nuevoAlumno = new Alumno(tipo, t);
        modeloEsp.getCola().encolar(nuevoAlumno, t);

        if(tipo == TipoAlumno.PRIMERO) {
            LlegaAAlumnado eventoLlega = new LlegaAAlumnado(0, nuevoAlumno); //hacer libreria para entrada
            eventos.agregar(eventoLlega); //
        } else {
            eventos.agregar(new InicioEntradaAlSistema(((LibreriaRutinasEsp)libreria).tiempoEntreArribosSuperiores(t), TipoAlumno.REGULAR));
            eventos.agregar(new IntentaInscripcionOnline(0, nuevoAlumno));
        }
        
    }
}
