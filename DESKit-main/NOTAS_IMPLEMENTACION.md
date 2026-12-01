# Notas de la implementación en DESKit (para el informe)

## Parámetros en una clase estática

Todos los parámetros y constantes del modelo están en una sola clase, `Parametros`, con
los mismos valores que las propiedades del modelo en SIMIO. Todos los tiempos están en
minutos y el reloj arranca en t = 0 a las 8:00 del día 1, cuando abre el SYSACAD.

- Es una clase de constantes (`final`, con constructor privado y todos sus campos
  `static final`), como `Math`. Al ser constantes que no cambian durante la corrida, no
  hay estado global que se pueda modificar por error.
- No se pasa por constructor (inyección de dependencias) porque DESKit crea el estado del
  sistema, los contadores, la librería y el reporte por reflexión con el constructor vacío.
- Solo dos clases leen `Parametros`:
  - `EstadoDelSistemaEsp.inicializar()`, que arma las entidades y les pasa sus valores por
    constructor (por ejemplo, la cantidad de empleados y las franjas de Alumnado).
  - `LibreriaRutinasEsp`, que genera los valores aleatorios (tiempo de atención, tiempo
    entre fallas, etc.).
- Los eventos no leen `Parametros`: le piden los valores a la librería o a las entidades.
  Así las rutinas quedan como en el MD, sin números sueltos, y si cambia una distribución
  se toca un solo lugar.
- Los factores experimentales (cantidad de empleados, factor de confiabilidad y tiempo de
  reparación) quedan con los valores del caso base. El diseño de experimentos se hace en
  SIMIO.

## Evento de inicio (`InicioSimulacion`)

DESKit acepta un solo evento inicial (el que se indica en `configuracion.xml`) y la rutina
de inicialización del estado del sistema no tiene acceso a la lista de eventos.

Cada evento primario programa al que le sigue, así que el modelo se arma como cadenas que
se alimentan solas. En este modelo hay cuatro cadenas independientes, y cada una necesita
un primer evento:

1. Arribos de alumnos de 1er año.
2. Arribos de alumnos de años superiores.
3. Fallas del servidor (Ocurre una falla → Termina la reparación → Ocurre una falla …).
4. Horario de Alumnado (Abre → Termina la franja → Abre …).

Por eso se agregó `InicioSimulacion`, un evento técnico que ocurre en t = 0 y solo
programa el primer evento de cada cadena: el primer arribo de cada tipo, la primera falla
y la primera apertura de Alumnado (t = 120, las 10:00). También programa `FinSimulacion`
(ver más abajo). No cambia el estado del sistema ni
corresponde a un evento del sistema real, por eso no figura en el MD.

## Eventos implementados

En la implementación, los eventos que el MD programa "en 0" y que no tienen sentido como
eventos aparte se ejecutan dentro de la rutina que los provoca: ocurren en el mismo
instante y son consecuencia directa de ese evento. El comportamiento es el mismo, y además
se evita que otro evento que cae en el mismo instante se ejecute en el medio (por ejemplo,
un alumno que llega justo cuando se libera un empleado y se "cuela" en la fila).

| Clase | Rutina del MD | Absorbe a (eventos del MD en 0) |
|---|---|---|
| `InicioSimulacion` | — (evento técnico) | — |
| `InicioEntradaAlSistema` | Inicio entrada al sistema | Fin entrada al sistema |
| `IntentaInscripcionOnline` | Intenta inscripción online | — |
| `LlegaAAlumnado` | Llega a Alumnado | Finaliza la incorporación de un Alumno (Cola) |
| `FinDeAtencion` | Fin de atención | Finaliza la remoción de un Alumno (Cola) e Inicio de atención del siguiente |
| `OcurreUnaFalla` | Ocurre una falla | — |
| `TerminaReparacion` | Termina la reparación | — |
| `Abre` | Abre | — |
| `TerminaLaFranja` | Termina la franja | — |
| `FinSimulacion` | — (evento técnico) | — |

Los eventos secundarios del MD (Se inscribe online, Decide reintentar, Decide ir a
Alumnado, Inicio de espera = Incorpora un Alumno, Inicio de atención, Remueve un Alumno,
Comienza el cierre, Cierra) no tienen clase propia: son ramas dentro de la rutina del
evento primario que los provoca.

"Intenta inscripción online" es distinto: en el MD es un evento primario con rutina propia,
y los reintentos son eventos programados. Por eso, aunque el primer intento ocurre en el
mismo instante en que el alumno de años superiores entra al sistema, `InicioEntradaAlSistema`
lo programa en 0 y lo ejecuta el núcleo del simulador, igual que los reintentos. Como los
tiempos de arribo y de falla son continuos, que coincidan exactamente con el intento es
prácticamente imposible, así que programarlo en 0 no cambia los resultados.

## Fin de la simulación y cierre de las mediciones

La simulación es terminante y corta por tiempo a la medianoche del día 5 (t = 6720,
`condicionFin` de tipo `tiempo` en `configuracion.xml`), igual que en SIMIO, donde dura
112 horas desde las 8:00 del día 1. El SYSACAD sigue funcionando después de que cierra
Alumnado, así que el día 5 termina a la medianoche y no a las 20:00. Al terminar hay que
"cerrar" las mediciones que se acumulan por tramos:

- **Tiempo con el servidor caído.** Se acumula recién cuando termina cada reparación. Si
  la simulación termina con el servidor caído (en el caso base pasa en casi todas las
  corridas), esa última caída no estaría contada. En 200 corridas de prueba, sin contarla
  el porcentaje de tiempo caído daba 69 %, y contándola, 95,5 %.
- **Área bajo la longitud de la cola.** Se acumula cada vez que cambia la cantidad de
  alumnos en la cola, así que falta el último tramo hasta el final.

Además, `GeneradorDeReportes` solo recibe los contadores estadísticos, así que el reporte
no puede leer el servidor ni la cola. Por eso, al terminar, los valores se pasan a los
contadores.

**Dónde se cierran: evento `FinSimulacion`.** `InicioSimulacion` programa un evento técnico,
`FinSimulacion`, en t = 6720. Su rutina llama a `cerrarMediciones(...)`, que guarda en los
contadores el tiempo caído (contando la caída en curso), el área de la cola y el instante
del cierre. Como `InicioSimulacion`, no corresponde a un evento del sistema real y no
figura en el MD.

**Por qué funciona el evento aparte.** En t = 6720 no hay ningún otro evento programado de
antemano: el último "Termina la franja" es a las 20:00 (t = 6480) y la siguiente apertura
sería al día siguiente. Los demás eventos tienen tiempos continuos, así que coincidir
exactamente con 6720 es prácticamente imposible. Esto importa porque DESKit desempata
comparando el tiempo que le falta a cada evento, que se calcula restando saltos uno por
uno, y el orden queda librado a errores de redondeo. En una versión anterior el fin era a
las 20:00 y coincidía con el último "Termina la franja": en 2000 corridas de prueba salía
primero cada uno la mitad de las veces, y si salía primero "Termina la franja" la
simulación cortaba sin ejecutar el evento de fin.

**Mediciones congeladas.** Por los mismos errores de redondeo, a veces el reloj queda
apenas por debajo de 6720 y DESKit ejecuta un evento más antes de cortar. Para que ese
evento no sume nada, después del cierre los contadores ignoran cualquier registro nuevo.

## Otras decisiones

- **Una sola clase de arribo para los dos tipos de alumno.** `InicioEntradaAlSistema`
  recibe el tipo en el constructor y programa el próximo arribo del mismo tipo, como en el
  MD (el tiempo entre arribos depende del Tipo).
- **Momento de llegada a Alumnado.** Usa la misma lógica que el proceso `Calcular_Traslado`
  de SIMIO. Se comparó con las fórmulas de SIMIO en 200.000 casos al azar a lo largo de
  los 5 días y dio exactamente lo mismo.
- **Llega a Alumnado no consulta si Alumnado está abierto, solo si hay empleados libres.**
  El momento de llegada ya garantiza que nadie llega fuera de horario. Si un alumno llega
  justo a las 10:00, "Abre" y "Llega a Alumnado" ocurren en el mismo instante y el orden
  entre ellos no está garantizado.
- **Tiempo hasta quedar inscripto.** Se mide desde el primer intento, como en SIMIO
  (`Tiempo_prom_desde_1er_intento_a_Inscribirse`). Para los alumnos de años superiores el
  primer intento es cuando entran al sistema (intentan online en ese mismo instante). Para
  los de 1er año es cuando llegan a Alumnado, así que no se cuenta la espera hasta que
  abre (por ejemplo, el que "arriba" a las 3 de la mañana empieza a contar a las 10:00).
- **Primer arribo de cada tipo a las 8:00.** El primer alumno de 1er año y el primero de
  años superiores llegan en t = 0, como en SIMIO (el *Time Offset* de los dos Sources es 0).
  Los siguientes llegan según el tiempo entre arribos.
- **Salidas del reporte.** El reporte muestra las 3 salidas finales: tiempo promedio hasta
  quedar inscripto, tiempo total con el servidor caído (en horas, como SIMIO) y tiempo promedio
  de espera en cola. Las 3 salidas que se sacaron del estudio (porcentaje de inscriptos al fin
  del día 1, porcentaje de no inscriptos al cierre del día 5 y longitud promedio de la cola)
  quedan comentadas en `GeneradorDeReportesEsp`.
- **Alumnado atiende a toda la fila al terminar la franja.** No ingresan alumnos nuevos,
  pero se sigue atendiendo hasta vaciar la fila, aunque eso se extienda fuera del horario.
  Es lo mismo que hace SIMIO, donde el Server de Alumnado tiene capacidad fija y el horario
  solo actúa sobre los momentos de llegada.
- **Semilla.** Los números aleatorios usan una semilla (por defecto 2026). Con la misma
  semilla se repite la misma corrida, y se puede cambiar sin recompilar
  (`java -Dsemilla=123 ...`) para correr réplicas.
