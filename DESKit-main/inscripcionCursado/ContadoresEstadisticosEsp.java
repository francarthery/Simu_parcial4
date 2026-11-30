package inscripcionCursado;
import des.ContadoresEstadisticos;

public class ContadoresEstadisticosEsp extends ContadoresEstadisticos {
    private double sumaTiemposHastaQuedarInscripto; // Suma de Alumno.horaInscripcion - hora del primer intento (ver Alumno.horaPrimerIntento)
    private double sumaTiempoEnCola; // Suma de Alumno.horaInicioAtencion - Alumno.horaLlegadaAlumnado
    private int cantidadAlumnosAtendidosAlumnado; // Alumnos que empezaron a ser atendidos (divide a sumaTiempoEnCola)
    private int cantidadAlumnosInscriptosDia1;
    private int cantidadAlumnosArribados; // Suma cuando el alumno entra al sistema
    private int cantidadAlumnosArribadosPrimero;
    private int cantidadAlumnosArribadosSuperior;
    private int cantidadAlumnosInscriptosTotal; // Suma cuando el alumno queda inscripto
    // No inscriptos al cierre del día 5 = cantidadAlumnosArribados - cantidadAlumnosInscriptosTotal (como en SIMIO).
    private int cantidadSuperioresInscriptosSysacad; // Alumnos de años superiores que se inscriben online
    private int cantidadSuperioresInscriptosAlumnado; // Alumnos de años superiores que se inscriben en Alumnado
    private double tiempoServidorCaido; // Se guarda al cerrar las mediciones, contando la caída en curso
    private double areaCola; // Se guarda al cerrar las mediciones. Longitud promedio = areaCola / tiempoFinMediciones
    private double tiempoFinMediciones;
    private boolean medicionesCerradas; // Después del cierre no se registra nada más

    public void inicializar() {
        this.tiempoServidorCaido = 0;
        this.areaCola = 0;
        this.tiempoFinMediciones = 0;
        this.medicionesCerradas = false;
        this.sumaTiemposHastaQuedarInscripto = 0;
        this.sumaTiempoEnCola = 0;
        this.cantidadAlumnosAtendidosAlumnado = 0;
        this.cantidadAlumnosInscriptosDia1 = 0;
        this.cantidadAlumnosArribados = 0;
        this.cantidadAlumnosInscriptosTotal = 0;
        this.cantidadAlumnosArribadosPrimero = 0;
        this.cantidadAlumnosArribadosSuperior = 0;
        this.cantidadSuperioresInscriptosSysacad = 0;
        this.cantidadSuperioresInscriptosAlumnado = 0;
    }

    public void cerrarMediciones(ServidorOnline servidor, Cola cola, double tiempoActual) {
        this.tiempoServidorCaido = servidor.tiempoCaidoHasta(tiempoActual);
        this.areaCola = cola.areaAcumuladaHasta(tiempoActual);
        this.tiempoFinMediciones = tiempoActual;
        this.medicionesCerradas = true;
    }

    public void registrarArribo(TipoAlumno tipo) {
        if (medicionesCerradas) {
            return;
        }
        this.cantidadAlumnosArribados++;
        if (tipo == TipoAlumno.PRIMERO) {
            this.cantidadAlumnosArribadosPrimero++;
        } else {
            this.cantidadAlumnosArribadosSuperior++;
        }
    }

    public void registrarInscripcion(double tiempoHastaQuedarInscripto, boolean esDia1) {
        if (medicionesCerradas) {
            return;
        }
        this.sumaTiemposHastaQuedarInscripto += tiempoHastaQuedarInscripto;
        this.cantidadAlumnosInscriptosTotal++;
        if (esDia1) {
            this.cantidadAlumnosInscriptosDia1++;
        }
    }

    public void registrarInscripcionSysacad() {
        if (medicionesCerradas) {
            return;
        }
        this.cantidadSuperioresInscriptosSysacad++; // Online solo se inscriben los de años superiores
    }

    public void registrarInscripcionAlumnado(TipoAlumno tipo) {
        if (medicionesCerradas) {
            return;
        }
        if (tipo == TipoAlumno.REGULAR) {
            this.cantidadSuperioresInscriptosAlumnado++;
        }
    }

    public void registrarInicioAtencion(double tiempoEnCola) {
        if (medicionesCerradas) {
            return;
        }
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

    public int getCantidadAlumnosArribadosPrimero() {
        return cantidadAlumnosArribadosPrimero;
    }

    public int getCantidadAlumnosArribadosSuperior() {
        return cantidadAlumnosArribadosSuperior;
    }

    public int getCantidadAlumnosInscriptosTotal() {
        return cantidadAlumnosInscriptosTotal;
    }

    public int getCantidadSuperioresInscriptosSysacad() {
        return cantidadSuperioresInscriptosSysacad;
    }

    public int getCantidadSuperioresInscriptosAlumnado() {
        return cantidadSuperioresInscriptosAlumnado;
    }

    public double getTiempoServidorCaido() {
        return tiempoServidorCaido;
    }

    public double getAreaCola() {
        return areaCola;
    }

    public double getTiempoFinMediciones() {
        return tiempoFinMediciones;
    }

    public boolean isMedicionesCerradas() {
        return medicionesCerradas;
    }
}
