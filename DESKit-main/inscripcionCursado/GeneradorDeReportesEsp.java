package inscripcionCursado;
import des.GeneradorDeReportes;
import des.ContadoresEstadisticos;

public class GeneradorDeReportesEsp extends GeneradorDeReportes {

    public void run(ContadoresEstadisticos contadores) {
        ContadoresEstadisticosEsp contadoresEsp = (ContadoresEstadisticosEsp) contadores;

        System.out.println("------------------------------------------------------");
        System.out.println("***REPORTE");
        System.out.println("------------------------------------------------------");
        if (!contadoresEsp.isMedicionesCerradas()) {
            System.out.println("Atención: las mediciones no se cerraron, los resultados pueden estar incompletos.");
        }

        tiempoPromedioHastaQuedarInscripto(contadoresEsp);
        porcentajeInscriptosDia1(contadoresEsp);
        porcentajeNoInscriptosDia5(contadoresEsp);
        longitudPromedioCola(contadoresEsp);
        porcentajeTiempoServidorCaido(contadoresEsp);
        tiempoPromedioEsperaEnCola(contadoresEsp);
        superioresInscriptosSysacad(contadoresEsp);
        superioresInscriptosAlumnado(contadoresEsp);
    }

    private void superioresInscriptosSysacad(ContadoresEstadisticosEsp contadores) {
        System.out.printf("Alumnos de años superiores inscriptos a través del SYSACAD: %d%n",
                contadores.getCantidadSuperioresInscriptosSysacad());
    }

    private void superioresInscriptosAlumnado(ContadoresEstadisticosEsp contadores) {
        System.out.printf("Alumnos de años superiores inscriptos a través de Alumnado: %d%n",
                contadores.getCantidadSuperioresInscriptosAlumnado());
    }

    private void tiempoPromedioHastaQuedarInscripto(ContadoresEstadisticosEsp contadores) {
        int inscriptos = contadores.getCantidadAlumnosInscriptosTotal();
        if (inscriptos == 0) {
            System.out.println("Tiempo promedio hasta quedar inscripto: sin alumnos inscriptos");
            return;
        }
        double promedio = contadores.getSumaTiemposHastaQuedarInscripto() / inscriptos;
        System.out.printf("Tiempo promedio hasta quedar inscripto: %.2f min%n", promedio);
    }

    //Los porcentajes se calculan sobre los alumnos que llegaron al sistema, como en SIMIO (TotalAlumnos)

    private void porcentajeInscriptosDia1(ContadoresEstadisticosEsp contadores) {
        double porcentaje = 100.0 * contadores.getCantidadAlumnosInscriptosDia1() / contadores.getCantidadAlumnosArribados();
        System.out.printf("Porcentaje de alumnos inscriptos al finalizar el día 1: %.2f %%%n", porcentaje);
    }

    private void porcentajeNoInscriptosDia5(ContadoresEstadisticosEsp contadores) {
        int arribados = contadores.getCantidadAlumnosArribados();
        int noInscriptos = arribados - contadores.getCantidadAlumnosInscriptosTotal();
        double porcentaje = 100.0 * noInscriptos / arribados;
        System.out.printf("Porcentaje de alumnos no inscriptos al cierre del día 5: %.2f %%%n", porcentaje);
    }

    private void longitudPromedioCola(ContadoresEstadisticosEsp contadores) {
        double promedio = contadores.getAreaCola() / contadores.getTiempoFinMediciones();
        System.out.printf("Longitud promedio de la cola de Alumnado: %.2f alumnos%n", promedio);
    }

    private void porcentajeTiempoServidorCaido(ContadoresEstadisticosEsp contadores) {
        double porcentaje = 100.0 * contadores.getTiempoServidorCaido() / contadores.getTiempoFinMediciones();
        System.out.printf("Porcentaje de tiempo con el servidor online caído: %.2f %%%n", porcentaje);
    }

    private void tiempoPromedioEsperaEnCola(ContadoresEstadisticosEsp contadores) {
        int atendidos = contadores.getCantidadAlumnosAtendidosAlumnado();
        if (atendidos == 0) {
            System.out.println("Tiempo promedio de espera en cola: sin alumnos atendidos en Alumnado");
            return;
        }
        double promedio = contadores.getSumaTiempoEnCola() / atendidos;
        System.out.printf("Tiempo promedio de espera en cola por alumno: %.2f min%n", promedio);
    }
}
