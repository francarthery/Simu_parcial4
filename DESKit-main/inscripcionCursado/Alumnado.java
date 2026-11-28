package inscripcionCursado;
import java.util.List;

public class Alumnado {
    private EstadoAlumnado estado;
    private int cantidadEmpleados;
    private int cantidadEmpleadosDisponibles;
    private List<FranjaHoraria> horarios;

    public Alumnado(EstadoAlumnado estado, int cantidadEmpleados, List<FranjaHoraria> horarios) {
        this.estado = estado;
        this.cantidadEmpleados = cantidadEmpleados;
        this.cantidadEmpleadosDisponibles = this.cantidadEmpleados;
        this.horarios = horarios;
    }
}
