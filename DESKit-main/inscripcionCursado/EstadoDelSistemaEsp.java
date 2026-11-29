package inscripcionCursado;
import des.EstadoDelSistema;

public class EstadoDelSistemaEsp extends EstadoDelSistema {
    private ServidorOnline servidorOnline;
    private Cola cola;
    private Alumnado alumnado;

    public void inicializar() {
        this.servidorOnline = new ServidorOnline();
        this.cola = new Cola();
        // A las 8:00 (t = 0) Alumnado está cerrado: lo abre el evento Abre a las 10:00
        this.alumnado = new Alumnado(EstadoAlumnado.CERRADO, Parametros.EMPLEADOS, Parametros.FRANJAS);
    }

    public ServidorOnline getServidorOnline() {
        return servidorOnline;
    }

    public Cola getCola() {
        return cola;
    }

    public Alumnado getAlumnado() {
        return alumnado;
    }    
}
