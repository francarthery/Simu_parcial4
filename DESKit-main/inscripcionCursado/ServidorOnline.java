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

}
