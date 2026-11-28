package inscripcionCursado;

public class Alumno {
    private TipoAlumno tipoAlumno;
    private Double horaArribo;
    private Double horaInscripcion;
    private EstadoInscripcion estadoInscripcion;
    private Double horaLlegadaAlumnado;
    private Double inicioAtencion;

    public Alumno(TipoAlumno tipoAlumno, Double horaArribo) {
        this.tipoAlumno = tipoAlumno;
        this.horaArribo = horaArribo;
        this.estadoInscripcion = EstadoInscripcion.NO_INSCRIPTO;
    }
    
}
