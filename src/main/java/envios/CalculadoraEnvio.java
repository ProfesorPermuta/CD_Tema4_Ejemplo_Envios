package envios;

public class CalculadoraEnvio {

    public double calcularCoste(double peso) {
        if (peso <= 0 || peso > 20) {
            throw new IllegalArgumentException("Peso no admitido: " + peso);
        }
        if (peso <= 1) {
            return 3.5;
        }
        if (peso <= 5) {
            return 5.0;
        }
        return 9.0;
    }
}
