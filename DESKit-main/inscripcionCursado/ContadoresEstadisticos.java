package inscripcionCursado;

public class ContadoresEstadisticos {
    private Double sumaTiemposHastaQuedarInscripto; // Suma Alumno.horaInscripcion - Alumno.horaArribo
    private Double sumaTiempoEnCola; // Suma Alumno.horaInscripcion / horaInicioAtencion - Alumno.horaArribo
    private int cantidadAlumnosInscriptosDia1;
    private int cantidadAlumnosNoInscriptosDia5;
    private int cantidadAlumnosArribados; // Suma cuando el alumno entra al sistema
    private int cantidadAlumnosInscriptosTotal; // Suma cuando el alumno queda inscripto
    //long promedio cola se calcula desde Cola y porcentaje de tiempo con el servidor caido se calcula desde ServidorOnline

    public ContadoresEstadisticos() {
        this.sumaTiemposHastaQuedarInscripto = 0.0;
        this.cantidadAlumnosArribados = 0;
        this.cantidadAlumnosInscriptosTotal = 0;
        this.cantidadAlumnosInscriptosDia1 = 0;
        this.cantidadAlumnosNoInscriptosDia5 = 0;
        this.sumaTiempoEnCola = 0.0;
    }

    public Double getSumaTiemposHastaQuedarInscripto() {
        return sumaTiemposHastaQuedarInscripto;
    }

    public Double getSumaTiempoEnCola() {
        return sumaTiempoEnCola;
    }

    public int getCantidadAlumnosInscriptosDia1() {
        return cantidadAlumnosInscriptosDia1;
    }

    public int getCantidadAlumnosNoInscriptosDia5() {
        return cantidadAlumnosNoInscriptosDia5;
    }

    public int getCantidadAlumnosArribados() {
        return cantidadAlumnosArribados;
    }

    public int getCantidadAlumnosInscriptosTotal() {
        return cantidadAlumnosInscriptosTotal;
    }
}
