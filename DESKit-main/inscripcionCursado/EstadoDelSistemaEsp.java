package inscripcionCursado;
import des.EstadoDelSistema;

public class EstadoDelSistemaEsp extends EstadoDelSistema {
    private ServidorOnline servidorOnline;
    private Cola cola;
    private Alumnado alumnado;

    public void inicializar() {
        this.servidorOnline = new ServidorOnline();
        this.cola = new Cola();
        this.alumnado = new Alumnado(EstadoAlumnado.ABIERTO, 5, null);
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
