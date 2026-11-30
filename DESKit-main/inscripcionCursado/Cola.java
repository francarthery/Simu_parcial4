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

    public void actualizarAreaAcumulada(Double tiempoActual) {
        Double tiempoTranscurrido = tiempoActual - this.tiempoUltimaActualizacion;
        this.areaAcumulada += alumnosCola.size() * tiempoTranscurrido;
        this.tiempoUltimaActualizacion = tiempoActual;
    }

    public void encolar(Alumno alumno, Double tiempoActual) {
        actualizarAreaAcumulada(tiempoActual);
        alumnosCola.add(alumno);
    }

    public Alumno desencolar(Double tiempoActual) {
        actualizarAreaAcumulada(tiempoActual);
        return alumnosCola.poll();
    }

    public boolean estaVacia() {
        return alumnosCola.isEmpty();
    }

    public double areaAcumuladaHasta(Double tiempoActual) {
        return areaAcumulada + alumnosCola.size() * (tiempoActual - tiempoUltimaActualizacion); //Suma el tramo desde la última actualización
    }
}
