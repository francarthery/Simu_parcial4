package inscripcionCursado;
import java.time.LocalTime;

public class FranjaHoraria {
    private LocalTime desde;
    private LocalTime hasta;

    public FranjaHoraria(LocalTime desde, LocalTime hasta) {
        this.desde = desde;
        this.hasta = hasta;
    }
}
