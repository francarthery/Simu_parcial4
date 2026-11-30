package inscripcionCursado;
import java.util.Random;

import des.LibreriaDeRutinas;

public class LibreriaRutinasEsp extends LibreriaDeRutinas {
    // Con la misma semilla se repite la misma corrida (útil para verificar y depurar)
    private final Random random = new Random(Parametros.SEMILLA);

    // ---------------- Generadores generales ----------------

    private double generarNumeroAleatorio() {
        return random.nextDouble(); // Número aleatorio en [0, 1)
    }

    public double distUniforme(double a, double b) {
        // Distribución uniforme entre a y b
        return a + (b - a) * generarNumeroAleatorio();
    }

    public double distExponencial(double lambda) {
        // Distribución exponencial con tasa lambda (media = 1 / lambda).
        // Se usa 1 - R para no calcular nunca log(0).
        return -Math.log(1 - generarNumeroAleatorio()) / lambda;
    }

    public double distTriangular(double min, double moda, double max) {
        // Distribución triangular por transformada inversa
        double r = generarNumeroAleatorio();
        double fModa = (moda - min) / (max - min); // F(moda)
        if (r < fModa) {
            return min + Math.sqrt(r * (max - min) * (moda - min));
        } else {
            return max - Math.sqrt((1 - r) * (max - min) * (max - moda));
        }
    }

    public double distWeibull(double forma, double escala) {
        // Distribución Weibull por transformada inversa, con el mismo orden que Random.Weibull(shape, scale) de SIMIO
        return escala * Math.pow(-Math.log(1 - generarNumeroAleatorio()), 1 / forma);
    }

    public double distNormal(double media, double desv) {
        // Distribución normal por el método de Box-Muller
        double r1 = 1 - generarNumeroAleatorio(); // en (0, 1] para no calcular log(0)
        double r2 = generarNumeroAleatorio();
        double z = Math.sqrt(-2 * Math.log(r1)) * Math.cos(2 * Math.PI * r2);
        return media + desv * z;
    }

    public double distLognormal(double normalMedia, double normalDesv) {
        // Distribución log-normal: X = e^N, con N ~ Normal(normalMedia, normalDesv).
        // Recibe los parámetros de la normal subyacente, igual que Random.Lognormal(normalMean, normalStdDev) de SIMIO
        return Math.exp(distNormal(normalMedia, normalDesv));
    }

    public boolean ocurreConProbabilidad(double p) {
        // Devuelve verdadero con probabilidad p
        return generarNumeroAleatorio() < p;
    }

    // ---------------- Rutinas propias del modelo ----------------

    public double tiempoInicioSimulacion() {
        // Tiempo del evento inicial (configuracion.xml): ocurre en t = 0
        return 0.0;
    }

    public boolean esPeriodoPico(double t) {
        // Período vigente (MD - Servidor Online): pico de 8 a 12 h del día 1
        return t < Parametros.LIMITE_PICO;
    }

    public double tiempoEntreArribos(TipoAlumno tipo, double t) {
        // Tiempo entre arribos (t1 del MD) según el Tipo de alumno y el período vigente
        return tipo == TipoAlumno.PRIMERO ? tiempoEntreArribosPrimero() : tiempoEntreArribosSuperiores(t);
    }

    public double tiempoEntreArribosPrimero() {
        // Exponencial: lambda = 1 / media
        return distExponencial(1 / Parametros.MEDIA_ARRIBO_PRIMERO);
    }

    public double tiempoEntreArribosSuperiores(double t) {
        // Exponencial según el período vigente: lambda = 1 / media
        double media = esPeriodoPico(t) ? Parametros.MEDIA_ARRIBO_PICO : Parametros.MEDIA_ARRIBO_RESTO;
        return distExponencial(1 / media);
    }

    public boolean decideReintentar() {
        // Con probabilidad X el alumno reintenta la inscripción online
        return ocurreConProbabilidad(Parametros.PROB_REINTENTAR);
    }

    public double tiempoEntreReintentos() {
        return distTriangular(Parametros.REINTENTO_MIN, Parametros.REINTENTO_MODA, Parametros.REINTENTO_MAX);
    }

    public boolean vaEnProximaFranja() {
        // Con probabilidad q va a Alumnado en la próxima franja; si no, al día hábil siguiente
        return ocurreConProbabilidad(Parametros.PROB_PROXIMA_FRANJA);
    }

    public double tiempoTraslado() {
        // Tiempo de viaje hasta Alumnado (años superiores)
        return distTriangular(Parametros.TRASLADO_MIN, Parametros.TRASLADO_MODA, Parametros.TRASLADO_MAX);
    }

    public double minutoDeAtencionDiaSiguiente() {
        // Para el que va al día hábil siguiente: en qué minuto del horario de atención llega,
        // contando solo los minutos con Alumnado abierto (igual que Random.Uniform(0, 8) horas en SIMIO).
        // Ejemplo: 0 a 180 cae en la franja de la mañana, 180 a 480 en la de la tarde.
        double minutosAbierto = 0;
        for (FranjaHoraria franja : Parametros.FRANJAS) {
            minutosAbierto += franja.getHasta() - franja.getDesde();
        }
        return distUniforme(0, minutosAbierto);
    }

    public double momentoLlegadaAlumnado(double t, TipoAlumno tipo, Alumnado alumnado) {
        // Función "Momento de llegada a Alumnado" del MD. Misma lógica que el proceso Calcular_Traslado de SIMIO:
        // - 1er año: sin traslado y siempre en la próxima franja.
        // - Años superiores, con probabilidad q: llega tras el traslado; si Alumnado está cerrado, espera la apertura.
        // - Años superiores, con probabilidad 1 - q: llega en un momento al azar del horario del día siguiente.
        // Devuelve un valor del reloj; en el evento, t3 = momentoLlegadaAlumnado(...) - t.
        if (tipo == TipoAlumno.PRIMERO) {
            return alumnado.ajustarAlHorario(t);
        }
        if (vaEnProximaFranja()) {
            return alumnado.ajustarAlHorario(t + tiempoTraslado());
        }
        return alumnado.momentoEnHorario(inicioDelDiaSiguiente(t), minutoDeAtencionDiaSiguiente());
    }

    private double inicioDelDiaSiguiente(double t) {
        // Valor del reloj a las 8:00 del día calendario siguiente. Como en SIMIO, el día cambia a la medianoche:
        // si intenta a las 3 de la mañana, el "día siguiente" es el que empieza la medianoche siguiente.
        double diaCalendario = Math.floor((t + Parametros.HORA_INICIO_RELOJ) / Parametros.MINUTOS_POR_DIA);
        return (diaCalendario + 1) * Parametros.MINUTOS_POR_DIA;
    }

    public double tiempoAtencionAlumnado() {
        return distUniforme(Parametros.TIEMPO_ATENCION_MIN, Parametros.TIEMPO_ATENCION_MAX);
    }

    public double tiempoEntreFallas(double t) {
        // Weibull con la escala del período vigente, multiplicada por el factor experimental
        double escala = esPeriodoPico(t) ? Parametros.ESCALA_FALLA_PICO : Parametros.ESCALA_FALLA_RESTO;
        return distWeibull(Parametros.FORMA_FALLAS, escala * Parametros.FACTOR_CONFIABILIDAD);
    }

    public double tiempoReparacion() {
        return distLognormal(Parametros.REPARACION_NORMAL_MEDIA, Parametros.REPARACION_NORMAL_DESV);
    }
}
