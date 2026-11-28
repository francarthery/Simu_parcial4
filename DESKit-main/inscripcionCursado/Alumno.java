package inscripcionCursado;

public class Alumno {
    private TipoAlumno tipoAlumno;
    private Double horaArribo; //entrada al sistema
    private Double horaInscripcion; //hora en la que el alumno queda inscripto
    private EstadoInscripcion estadoInscripcion;
    private Double horaLlegadaAlumnado; //hora llegada alumnado
    private Double horaInicioAtencion;

    public Alumno(TipoAlumno tipoAlumno, Double horaArribo) {
        this.tipoAlumno = tipoAlumno;
        this.horaArribo = horaArribo;
        this.estadoInscripcion = EstadoInscripcion.NO_INSCRIPTO;
    }

}
