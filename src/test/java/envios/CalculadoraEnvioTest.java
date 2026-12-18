package envios;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import static org.junit.jupiter.api.Assertions.*;

class CalculadoraEnvioTest {

    @Test
    @DisplayName("P01: calcularCoste - Caso normal - Cobrar un paquete ligero")
    void p01_ligero() {
        // Arrange
        CalculadoraEnvio calculadora = new CalculadoraEnvio();
        double peso = 0.5;
        double esperado = 3.5;

        // Act
        double resultado = calculadora.calcularCoste(peso);

        // Assert
        assertEquals(esperado, resultado, 0.001, "Un paquete de 0.5 kg debe costar 3.5");
    }

    @Test
    @DisplayName("P02: calcularCoste - Caso normal - Cobrar un paquete mediano")
    void p02_mediano() {
        // Arrange
        CalculadoraEnvio calculadora = new CalculadoraEnvio();
        double peso = 3.0;
        double esperado = 5.0;

        // Act
        double resultado = calculadora.calcularCoste(peso);

        // Assert
        assertEquals(esperado, resultado, 0.001, "Un paquete de 3.0 kg debe costar 5.0");
    }

    @Test
    @DisplayName("P03: calcularCoste - Caso normal - Cobrar un paquete pesado")
    void p03_pesado() {
        // Arrange
        CalculadoraEnvio calculadora = new CalculadoraEnvio();
        double peso = 12.0;
        double esperado = 9.0;

        // Act
        double resultado = calculadora.calcularCoste(peso);

        // Assert
        assertEquals(esperado, resultado, 0.001, "Un paquete de 12.0 kg debe costar 9.0");
    }

    @Test
    @DisplayName("P04: calcularCoste - Valor límite - Aplicar la tarifa ligera con 1 kg justo")
    void p04_unKiloJusto() {
        // Arrange
        CalculadoraEnvio calculadora = new CalculadoraEnvio();
        double peso = 1.0;
        double esperado = 3.5;

        // Act
        double resultado = calculadora.calcularCoste(peso);

        // Assert
        assertEquals(esperado, resultado, 0.001, "Un paquete de 1.0 kg debe costar 3.5");
    }

    @Test
    @DisplayName("P05: calcularCoste - Valor límite - Aplicar la tarifa mediana al pasar de 1 kg")
    void p05_pasaDeUnKilo() {
        // Arrange
        CalculadoraEnvio calculadora = new CalculadoraEnvio();
        double peso = 1.01;
        double esperado = 5.0;

        // Act
        double resultado = calculadora.calcularCoste(peso);

        // Assert
        assertEquals(esperado, resultado, 0.001, "Un paquete de 1.01 kg debe costar 5.0");
    }

    @Test
    @DisplayName("P06: calcularCoste - Valor límite - Aplicar la tarifa mediana con 5 kg justos")
    void p06_cincoKilosJustos() {
        // Arrange
        CalculadoraEnvio calculadora = new CalculadoraEnvio();
        double peso = 5.0;
        double esperado = 5.0;

        // Act
        double resultado = calculadora.calcularCoste(peso);

        // Assert
        assertEquals(esperado, resultado, 0.001, "Un paquete de 5.0 kg debe costar 5.0");
    }

    @Test
    @DisplayName("P07: calcularCoste - Valor límite - Aplicar la tarifa pesada al pasar de 5 kg")
    void p07_pasaDeCincoKilos() {
        // Arrange
        CalculadoraEnvio calculadora = new CalculadoraEnvio();
        double peso = 5.01;
        double esperado = 9.0;

        // Act
        double resultado = calculadora.calcularCoste(peso);

        // Assert
        assertEquals(esperado, resultado, 0.001, "Un paquete de 5.01 kg debe costar 9.0");
    }

    @Test
    @DisplayName("P08: calcularCoste - Valor límite - Aceptar el peso máximo")
    void p08_pesoMaximo() {
        // Arrange
        CalculadoraEnvio calculadora = new CalculadoraEnvio();
        double peso = 20.0;
        double esperado = 9.0;

        // Act
        double resultado = calculadora.calcularCoste(peso);

        // Assert
        assertEquals(esperado, resultado, 0.001, "Un paquete de 20.0 kg debe costar 9.0");
    }

    @Test
    @DisplayName("P09: calcularCoste - Valor límite - Aceptar el peso mínimo")
    void p09_pesoMinimo() {
        // Arrange
        CalculadoraEnvio calculadora = new CalculadoraEnvio();
        double peso = 0.01;
        double esperado = 3.5;

        // Act
        double resultado = calculadora.calcularCoste(peso);

        // Assert
        assertEquals(esperado, resultado, 0.001, "Un paquete de 0.01 kg debe costar 3.5");
    }

    @Test
    @DisplayName("P10: calcularCoste - Valor límite - Rechazar un peso de cero")
    void p10_pesoCero() {
        // Arrange
        CalculadoraEnvio calculadora = new CalculadoraEnvio();
        double peso = 0.0;

        // Act
        Executable accion = () -> calculadora.calcularCoste(peso);

        // Assert
        assertThrows(IllegalArgumentException.class, accion, "Un peso de 0.0 kg debe rechazarse");
    }

    @Test
    @DisplayName("P11: calcularCoste - Valor límite - Rechazar un peso que supera el máximo")
    void p11_superaElMaximo() {
        // Arrange
        CalculadoraEnvio calculadora = new CalculadoraEnvio();
        double peso = 20.01;

        // Act
        Executable accion = () -> calculadora.calcularCoste(peso);

        // Assert
        assertThrows(IllegalArgumentException.class, accion, "Un peso de 20.01 kg debe rechazarse");
    }

    @Test
    @DisplayName("P12: calcularCoste - Caso de error - Rechazar un peso negativo")
    void p12_pesoNegativo() {
        // Arrange
        CalculadoraEnvio calculadora = new CalculadoraEnvio();
        double peso = -4.0;

        // Act
        Executable accion = () -> calculadora.calcularCoste(peso);

        // Assert
        assertThrows(IllegalArgumentException.class, accion, "Un peso de -4.0 kg debe rechazarse");
    }
}
