# Tema 4 · Coste de un envío

## Enunciado

```mermaid
classDiagram
    class CalculadoraEnvio {
        +calcularCoste(peso: double): double
    }
```

`calcularCoste` recibe el peso en kilos y devuelve el coste en euros:

| Peso | Coste |
|------|-------|
| Más de 0 y hasta 1 kg | 3.50 |
| Más de 1 y hasta 5 kg | 5.00 |
| Más de 5 y hasta 20 kg | 9.00 |

Cualquier otro peso lanza `IllegalArgumentException`. Los pesos se indican con dos decimales como máximo.

## Qué se pide:

1. **Diseña** las pruebas por escrito con la plantilla: casos normales, valores límite y casos de error.
2. **Programa** la clase y sus tests con JUnit 5, siguiendo el formato AAA.
3. Pon `@DisplayName` en cada test y una **descripción** en cada assert.
4. **Ejecuta con cobertura** y revisa qué líneas y ramas quedan sin probar.

## Solución

- `diseno.md`: diseño escrito de las pruebas.
- `src/`: código y tests.

Intenta resolverlo antes de mirarla. Para ejecutar las pruebas (JDK 17 o superior):

```bash
mvn test
```
