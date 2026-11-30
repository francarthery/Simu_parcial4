package inscripcionCursado;

public class ServidorOnline {
    private EstadoServidor estado;
    private Double tiempoTotalCaido;
    private Double tiempoInicioCaida;

    public ServidorOnline() {
        this.estado = EstadoServidor.FUNCIONANDO;
        this.tiempoTotalCaido = 0.0;
        this.tiempoInicioCaida = 0.0; //Cuidado: este valor se setea cuando el servidor cae, no al inicio de la simulación
    }

    public boolean estaDisponible() {
        return estado == EstadoServidor.FUNCIONANDO;
    }

    public void caer(double tiempoActual) {
        if (estado == EstadoServidor.FUNCIONANDO) {
            estado = EstadoServidor.CAIDO;
            tiempoInicioCaida = tiempoActual;
        }
    }

    public void reparar(double tiempoActual) {
        if (estado == EstadoServidor.CAIDO) {
            estado = EstadoServidor.FUNCIONANDO;
            tiempoTotalCaido = tiempoTotalCaido + (tiempoActual - tiempoInicioCaida);
            tiempoInicioCaida = 0.0; //Se resetea el tiempo de inicio de caída
        }
    }

    public double tiempoCaidoHasta(double tiempoActual) {
        if (estado == EstadoServidor.CAIDO) {
            return tiempoTotalCaido + (tiempoActual - tiempoInicioCaida); //Suma la caída que sigue en curso
        }
        return tiempoTotalCaido;
    }

}
