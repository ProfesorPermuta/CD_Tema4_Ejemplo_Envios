# Diseño de las pruebas: 01-envios

**P01**: calcularCoste - Caso normal - Cobrar un paquete ligero

**Valores Entrada:**
- Parametros entrada: `peso = 0.5`
- Estado inicial: no aplica

**Valores salida**
- Retorno esperado: `3.5`
- Estado final: no aplica
- Excepción lanzada: ninguna

---

**P02**: calcularCoste - Caso normal - Cobrar un paquete mediano

**Valores Entrada:**
- Parametros entrada: `peso = 3.0`
- Estado inicial: no aplica

**Valores salida**
- Retorno esperado: `5.0`
- Estado final: no aplica
- Excepción lanzada: ninguna

---

**P03**: calcularCoste - Caso normal - Cobrar un paquete pesado

**Valores Entrada:**
- Parametros entrada: `peso = 12.0`
- Estado inicial: no aplica

**Valores salida**
- Retorno esperado: `9.0`
- Estado final: no aplica
- Excepción lanzada: ninguna

---

**P04**: calcularCoste - Valor límite - Aplicar la tarifa ligera con 1 kg justo

**Valores Entrada:**
- Parametros entrada: `peso = 1.0`
- Estado inicial: no aplica

**Valores salida**
- Retorno esperado: `3.5`
- Estado final: no aplica
- Excepción lanzada: ninguna

---

**P05**: calcularCoste - Valor límite - Aplicar la tarifa mediana al pasar de 1 kg

**Valores Entrada:**
- Parametros entrada: `peso = 1.01`
- Estado inicial: no aplica

**Valores salida**
- Retorno esperado: `5.0`
- Estado final: no aplica
- Excepción lanzada: ninguna

---

**P06**: calcularCoste - Valor límite - Aplicar la tarifa mediana con 5 kg justos

**Valores Entrada:**
- Parametros entrada: `peso = 5.0`
- Estado inicial: no aplica

**Valores salida**
- Retorno esperado: `5.0`
- Estado final: no aplica
- Excepción lanzada: ninguna

---

**P07**: calcularCoste - Valor límite - Aplicar la tarifa pesada al pasar de 5 kg

**Valores Entrada:**
- Parametros entrada: `peso = 5.01`
- Estado inicial: no aplica

**Valores salida**
- Retorno esperado: `9.0`
- Estado final: no aplica
- Excepción lanzada: ninguna

---

**P08**: calcularCoste - Valor límite - Aceptar el peso máximo

**Valores Entrada:**
- Parametros entrada: `peso = 20.0`
- Estado inicial: no aplica

**Valores salida**
- Retorno esperado: `9.0`
- Estado final: no aplica
- Excepción lanzada: ninguna

---

**P09**: calcularCoste - Valor límite - Aceptar el peso mínimo

**Valores Entrada:**
- Parametros entrada: `peso = 0.01`
- Estado inicial: no aplica

**Valores salida**
- Retorno esperado: `3.5`
- Estado final: no aplica
- Excepción lanzada: ninguna

---

**P10**: calcularCoste - Valor límite - Rechazar un peso de cero

**Valores Entrada:**
- Parametros entrada: `peso = 0.0`
- Estado inicial: no aplica

**Valores salida**
- Retorno esperado: ninguno (se lanza una excepción)
- Estado final: no aplica
- Excepción lanzada: `IllegalArgumentException`

---

**P11**: calcularCoste - Valor límite - Rechazar un peso que supera el máximo

**Valores Entrada:**
- Parametros entrada: `peso = 20.01`
- Estado inicial: no aplica

**Valores salida**
- Retorno esperado: ninguno (se lanza una excepción)
- Estado final: no aplica
- Excepción lanzada: `IllegalArgumentException`

---

**P12**: calcularCoste - Caso de error - Rechazar un peso negativo

**Valores Entrada:**
- Parametros entrada: `peso = -4.0`
- Estado inicial: no aplica

**Valores salida**
- Retorno esperado: ninguno (se lanza una excepción)
- Estado final: no aplica
- Excepción lanzada: `IllegalArgumentException`
