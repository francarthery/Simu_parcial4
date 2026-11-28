package inscripcionCursado;
import java.util.Queue;
import java.util.ArrayDeque;

public class Cola {
    private Queue<Alumno> alumnosCola;
    private Double areaAcumulada; //suma alumnos en cola * tiempo que estuvieron en cola. Usado para longitudPromedioCola
    private Double tiempoUltimaActualizacion;

    public Cola() {
        alumnosCola = new ArrayDeque<Alumno>();
        this.areaAcumulada = 0.0;
        this.tiempoUltimaActualizacion = 0.0;
    }
}
