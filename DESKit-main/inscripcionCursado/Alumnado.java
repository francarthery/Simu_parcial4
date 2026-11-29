package inscripcionCursado;
import java.util.List;

public class Alumnado {
    private EstadoAlumnado estado;
    private int cantidadEmpleados;
    private int cantidadEmpleadosDisponibles;
    private List<FranjaHoraria> horarios;

    public Alumnado(EstadoAlumnado estado, int cantidadEmpleados, List<FranjaHoraria> horarios) {
        this.estado = estado;
        this.cantidadEmpleados = cantidadEmpleados;
        this.cantidadEmpleadosDisponibles = this.cantidadEmpleados;
        this.horarios = horarios;
    }

    // ---------------- Horario de atención ----------------
    // Los tiempos son valores del reloj. Las franjas se repiten todos los días a partir de las 8:00
    // (t = 0, 1440, 2880, ...). Fines de semana no hay: los 5 días son hábiles y seguidos.

    /** Devuelve t si en ese momento Alumnado atiende; si no, la próxima apertura. */
    public double ajustarAlHorario(double t) {
        for (double inicioDia = inicioDelDia(t); ; inicioDia += Parametros.MINUTOS_POR_DIA) {
            for (FranjaHoraria franja : horarios) {
                if (t < inicioDia + franja.getDesde()) {
                    return inicioDia + franja.getDesde();
                }
                if (t < inicioDia + franja.getHasta()) {
                    return t;
                }
            }
        }
    }

    /** Hora de próxima apertura (MD): la primera apertura posterior a t. */
    public double proximaApertura(double t) {
        for (double inicioDia = inicioDelDia(t); ; inicioDia += Parametros.MINUTOS_POR_DIA) {
            for (FranjaHoraria franja : horarios) {
                if (inicioDia + franja.getDesde() > t) {
                    return inicioDia + franja.getDesde();
                }
            }
        }
    }

    /** Hora de fin de la franja (MD): cuándo termina la franja que contiene a t. */
    public double finDeFranja(double t) {
        double inicioDia = inicioDelDia(t);
        for (FranjaHoraria franja : horarios) {
            if (t >= inicioDia + franja.getDesde() && t < inicioDia + franja.getHasta()) {
                return inicioDia + franja.getHasta();
            }
        }
        throw new IllegalStateException("t = " + t + " no está dentro de una franja de atención");
    }

    /**
     * Momento del día que empieza en inicioDia en el que se cumplen minutoAbierto minutos
     * de atención. Ejemplo: 0 es la apertura de la mañana; 180, la apertura de la tarde.
     */
    public double momentoEnHorario(double inicioDia, double minutoAbierto) {
        for (FranjaHoraria franja : horarios) {
            double duracion = franja.getHasta() - franja.getDesde();
            if (minutoAbierto < duracion) {
                return inicioDia + franja.getDesde() + minutoAbierto;
            }
            minutoAbierto -= duracion;
        }
        throw new IllegalArgumentException("minutoAbierto supera las horas de atención del día");
    }

    private double inicioDelDia(double t) {
        // Valor del reloj a las 8:00 del día (en el reloj) al que pertenece t
        return Math.floor(t / Parametros.MINUTOS_POR_DIA) * Parametros.MINUTOS_POR_DIA;
    }
}
