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

    public void inscribir(double hora) {
        this.horaInscripcion = hora;
        this.estadoInscripcion = EstadoInscripcion.INSCRIPTO;
    }

    public void llegarAAlumnado(double hora) {
        this.horaLlegadaAlumnado = hora;
    }

    public void iniciarAtencion(double hora) {
        this.horaInicioAtencion = hora;
    }

    public double horaPrimerIntento() {
        //1er año: su primer intento es cuando llega a Alumnado. Años superiores: cuando entra al sistema
        if (tipoAlumno == TipoAlumno.PRIMERO) {
            return horaLlegadaAlumnado;
        }
        return horaArribo;
    }

    public double tiempoHastaQuedarInscripto() {
        return horaInscripcion - horaPrimerIntento();
    }

    public double tiempoDeEsperaEnCola() {
        return horaInicioAtencion - horaLlegadaAlumnado; //Es 0 si lo atienden apenas llega
    }

    public TipoAlumno getTipoAlumno() {
        return tipoAlumno;
    }

    public Double getHoraArribo() {
        return horaArribo;
    }

    public Double getHoraInscripcion() {
        return horaInscripcion;
    }

    public EstadoInscripcion getEstadoInscripcion() {
        return estadoInscripcion;
    }

    public Double getHoraLlegadaAlumnado() {
        return horaLlegadaAlumnado;
    }

    public Double getHoraInicioAtencion() {
        return horaInicioAtencion;
    }
}
