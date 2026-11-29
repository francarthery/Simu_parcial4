package inscripcionCursado;
import des.ContadoresEstadisticos;

public class ContadoresEstadisticosEsp extends ContadoresEstadisticos {
    private double sumaTiemposHastaQuedarInscripto; // Suma de Alumno.horaInscripcion - Alumno.horaArribo
    private double sumaTiempoEnCola; // Suma de Alumno.horaInicioAtencion - Alumno.horaLlegadaAlumnado
    private int cantidadAlumnosAtendidosAlumnado; // Alumnos que empezaron a ser atendidos (divide a sumaTiempoEnCola)
    private int cantidadAlumnosInscriptosDia1;
    private int cantidadAlumnosArribados; // Suma cuando el alumno entra al sistema
    private int cantidadAlumnosInscriptosTotal; // Suma cuando el alumno queda inscripto
    // No inscriptos al cierre del día 5 = Parametros.TOTAL_ALUMNOS - cantidadAlumnosInscriptosTotal.
    // La longitud promedio de la cola se calcula desde Cola y el % de tiempo caído desde ServidorOnline.

    public void inicializar() {
        this.sumaTiemposHastaQuedarInscripto = 0;
        this.sumaTiempoEnCola = 0;
        this.cantidadAlumnosAtendidosAlumnado = 0;
        this.cantidadAlumnosInscriptosDia1 = 0;
        this.cantidadAlumnosArribados = 0;
        this.cantidadAlumnosInscriptosTotal = 0;
    }

    public void registrarArribo() {
        this.cantidadAlumnosArribados++;
    }

    public void registrarInscripcion(double tiempoHastaQuedarInscripto, boolean esDia1) {
        this.sumaTiemposHastaQuedarInscripto += tiempoHastaQuedarInscripto;
        this.cantidadAlumnosInscriptosTotal++;
        if (esDia1) {
            this.cantidadAlumnosInscriptosDia1++;
        }
    }

    public void registrarInicioAtencion(double tiempoEnCola) {
        this.sumaTiempoEnCola += tiempoEnCola;
        this.cantidadAlumnosAtendidosAlumnado++;
    }

    public double getSumaTiemposHastaQuedarInscripto() {
        return sumaTiemposHastaQuedarInscripto;
    }

    public double getSumaTiempoEnCola() {
        return sumaTiempoEnCola;
    }

    public int getCantidadAlumnosAtendidosAlumnado() {
        return cantidadAlumnosAtendidosAlumnado;
    }

    public int getCantidadAlumnosInscriptosDia1() {
        return cantidadAlumnosInscriptosDia1;
    }

    public int getCantidadAlumnosArribados() {
        return cantidadAlumnosArribados;
    }

    public int getCantidadAlumnosInscriptosTotal() {
        return cantidadAlumnosInscriptosTotal;
    }
}
