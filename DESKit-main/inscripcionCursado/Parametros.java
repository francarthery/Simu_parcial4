package inscripcionCursado;
import java.util.List;

/**
 * Parámetros del modelo, con los mismos valores que las propiedades del modelo en SIMIO.
 * Todos los tiempos están en minutos. El reloj arranca en t = 0 a las 8:00 del día 1
 * (cuando abre el SYSACAD), así que cada día dura 1440 minutos a partir de las 8:00.
 */
public final class Parametros {

    private Parametros() {
    }

    // ---------------- Constantes del sistema ----------------
    public static final int CANT_ALUMNOS_PRIMERO = 469;
    public static final int CANT_ALUMNOS_SUPERIORES = 664;
    public static final int TOTAL_ALUMNOS = CANT_ALUMNOS_PRIMERO + CANT_ALUMNOS_SUPERIORES;

    public static final int DIAS = 5;
    public static final double MINUTOS_POR_DIA = 1440;
    // Hora real en la que arranca el reloj (8:00), en minutos desde la medianoche
    public static final double HORA_INICIO_RELOJ = 8 * 60;
    // Horario de Alumnado, en minutos desde las 8:00 de cada día
    public static final List<FranjaHoraria> FRANJAS = List.of(
            new FranjaHoraria(120, 300),   // de 10:00 a 13:00
            new FranjaHoraria(420, 720));  // de 15:00 a 20:00
    // Fin de la simulación: medianoche del día 5, como en SIMIO (112 horas desde las 8:00 del día 1)
    public static final double FIN_SIMULACION = DIAS * MINUTOS_POR_DIA - HORA_INICIO_RELOJ;
    // Período pico: de 8:00 a 12:00 del día 1
    public static final double LIMITE_PICO = 240;
    // Fin del día 1 (medianoche), para contar los inscriptos del día 1
    public static final double FIN_DIA_1 = 960;

    // Semilla de los números aleatorios. No es un factor: sirve para correr réplicas distintas
    // y comparar con SIMIO sin recompilar, por ejemplo: java -Dsemilla=123 ...
    public static final long SEMILLA = Long.getLong("semilla", 2026);

    // ---------------- Factores experimentales (caso base) ----------------
    // El diseño de experimentos se hace en SIMIO; acá quedan los valores del caso base.
    // Cantidad de empleados de Alumnado
    public static final int EMPLEADOS = 4;
    // Tiempo entre fallas ~ Weibull(forma, escala * FACTOR_CONFIABILIDAD) según el período vigente.
    // FACTOR_CONFIABILIDAD multiplica la escala de los dos períodos (FactorConfiabilidad en SIMIO).
    public static final double FACTOR_CONFIABILIDAD = 3;
    public static final double FORMA_FALLAS = 0.75;
    public static final double ESCALA_FALLA_PICO = 5;
    public static final double ESCALA_FALLA_RESTO = 100;
    // Tiempo de reparación ~ Lognormal con los parámetros de la normal subyacente (ln X),
    // igual que Random.Lognormal(normalMean, normalStdDev) de SIMIO
    public static final double REPARACION_NORMAL_MEDIA = 2.768;
    public static final double REPARACION_NORMAL_DESV = 1.177; // en SIMIO figura 2.88 (error de tipeo)

    // ---------------- Arribos: exponenciales, se cargan las medias (como en SIMIO) ----------------
    public static final double MEDIA_ARRIBO_PICO = 0.09375;   // años superiores, período pico
    public static final double MEDIA_ARRIBO_RESTO = 15;       // años superiores, resto de la semana
    public static final double MEDIA_ARRIBO_PRIMERO = 15.679; // 1er año

    // ---------------- Reintentos y decisión de ir a Alumnado ----------------
    public static final double PROB_REINTENTAR = 0.667;       // X
    public static final double PROB_PROXIMA_FRANJA = 0.5;     // q
    // Tiempo entre reintentos ~ Triangular(min, moda, max) = (aReintento, cReintento, bReintento) en SIMIO
    public static final double REINTENTO_MIN = 1, REINTENTO_MODA = 3, REINTENTO_MAX = 10;
    // Tiempo de traslado a Alumnado (años superiores) ~ Triangular(min, moda, max). Los de 1er año no tienen traslado.
    public static final double TRASLADO_MIN = 19, TRASLADO_MODA = 25, TRASLADO_MAX = 30;

    // ---------------- Alumnado ----------------
    // Tiempo de atención ~ Uniforme(min, max)
    public static final double TIEMPO_ATENCION_MIN = 1, TIEMPO_ATENCION_MAX = 8;
}
