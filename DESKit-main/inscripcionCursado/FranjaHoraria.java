package inscripcionCursado;

/** Franja de atención de Alumnado, en minutos desde las 8:00 de cada día. */
public class FranjaHoraria {
    private final double desde;
    private final double hasta;

    public FranjaHoraria(double desde, double hasta) {
        this.desde = desde;
        this.hasta = hasta;
    }

    public double getDesde() {
        return desde;
    }

    public double getHasta() {
        return hasta;
    }
}
