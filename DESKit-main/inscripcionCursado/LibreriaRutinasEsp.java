package inscripcionCursado;
import des.LibreriaDeRutinas;

public class LibreriaRutinasEsp extends LibreriaDeRutinas {
    private double generarNumeroAleatorio() {
        return Math.random(); // Genera un número aleatorio entre 0 y 1
    }

    public double distUniforme(double a, double b) {
        // Distribución uniforme entre a y b
        return a + (b - a) * generarNumeroAleatorio();
    }

    public double distExponencial(double lambda) {
        // Distribución exponencial con parámetro lambda
        return -Math.log(generarNumeroAleatorio()) / lambda;
    }

    public double distTriangular(double a, double b, double c) {
        // Distribución triangular con parámetros a, b y c
        double randomValue = generarNumeroAleatorio();
        if (randomValue < (b - a) / (c - a)) {
            return a + Math.sqrt(randomValue * (b - a) * (c - a));
        } else {
            return c - Math.sqrt((1 - randomValue) * (c - b) * (c - a));
        }
    }

}
