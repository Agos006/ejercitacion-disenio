# Ejercicio 3.E1.06 — Sistema de procesamiento de pagos mediante Factory Method

## 1. Descripción del ejercicio

El ejercicio consiste en desarrollar un sistema de procesamiento de pagos que permita realizar operaciones mediante diferentes medios de pago: tarjeta de crédito, transferencia bancaria y monedero digital.

Cada medio de pago tiene sus propias condiciones, como un monto mínimo permitido y una comisión o recargo que se aplica al importe original.

Para resolverlo se utiliza el patrón de diseño creacional **Factory Method**, que permite delegar la creación de las diferentes pasarelas de pago a clases creadoras específicas.

Además, el sistema incorpora la generación de comprobantes para registrar el resultado de cada operación.

## 2. Objetivo

Aplicar el patrón Factory Method para crear diferentes pasarelas de pago, separando la lógica de creación de los objetos de la lógica encargada de procesar las órdenes.

Se busca:

- Definir una interfaz común para las pasarelas de pago.
- Implementar diferentes medios de pago.
- Establecer montos mínimos según cada medio.
- Aplicar comisiones o recargos específicos.
- Validar que el importe de una orden alcance el mínimo requerido.
- Generar comprobantes con los datos de cada operación.
- Mantener separada la selección del medio de pago de la lógica principal del servicio.

## 3. Patrón de diseño utilizado: Factory Method

El patrón **Factory Method** permite delegar la creación de objetos a diferentes clases creadoras.

En este ejercicio, la clase abstracta `CreadorPasarela` declara el método `crearPasarela()`, que es implementado por los creadores concretos:

- `CreadorTarjeta`.
- `CreadorTransferencia`.
- `CreadorMonedero`.

Cada creador devuelve una instancia de la pasarela correspondiente.

Además, la clase abstracta contiene el método `obtenerPasarela()`, que utiliza el Factory Method y verifica que el monto de la operación alcance el mínimo establecido por la pasarela creada.

De esta manera, el servicio de pagos puede trabajar con diferentes medios sin depender directamente de sus implementaciones concretas.

## 4. Estructura del proyecto

El proyecto está compuesto por los siguientes archivos:

| Archivo | Responsabilidad |
|---|---|
| `PasarelaPago.java` | Define la interfaz común para las pasarelas de pago. |
| `PasarelaTarjeta.java` | Implementa el pago mediante tarjeta de crédito. |
| `PasarelaTransferencia.java` | Implementa el pago mediante transferencia bancaria. |
| `PasarelaMonedero.java` | Implementa el pago mediante monedero digital. |
| `CreadorPasarela.java` | Clase abstracta que declara el Factory Method y valida el monto mínimo. |
| `CreadorTarjeta.java` | Crea objetos de tipo `PasarelaTarjeta`. |
| `CreadorTransferencia.java` | Crea objetos de tipo `PasarelaTransferencia`. |
| `CreadorMonedero.java` | Crea objetos de tipo `PasarelaMonedero`. |
| `SelectorCreador.java` | Selecciona el creador correspondiente según el medio de pago de la orden. |
| `Orden.java` | Representa una orden con los datos del cliente, monto y medio de pago. |
| `ServicioPagos.java` | Coordina la selección de la pasarela y el procesamiento del pago. |
| `Comprobante.java` | Representa el comprobante generado para cada operación. |
| `Main.java` | Contiene el punto de entrada y ejecuta las pruebas del sistema. |

## 5. Funcionamiento de las clases principales

### Interfaz PasarelaPago

Define los métodos que deben implementar todas las pasarelas de pago:

- `getMontoMinimo()`: devuelve el monto mínimo permitido.
- `getNombre()`: devuelve el nombre del medio de pago.
- `cobrar(double monto)`: procesa el cobro y devuelve un comprobante.

Esta interfaz permite que el servicio trabaje con diferentes medios de pago mediante una estructura común.

### PasarelaTarjeta

Implementa la interfaz `PasarelaPago` y representa los pagos realizados mediante tarjeta de crédito.

Sus características son:

- Monto mínimo: 100.
- Comisión: recargo del 5% sobre el monto original.

Cuando se ejecuta el método `cobrar()`, calcula la comisión y genera un comprobante.

### PasarelaTransferencia

Implementa la interfaz `PasarelaPago` y representa los pagos mediante transferencia bancaria.

Sus características son:

- Monto mínimo: 1000.
- Comisión: importe fijo de 150.

El método `cobrar()` calcula el total correspondiente y genera el comprobante.

### PasarelaMonedero

Implementa la interfaz `PasarelaPago` y representa los pagos mediante monedero digital.

Sus características son:

- Monto mínimo: 10.
- Comisión: 2% sobre el monto original.

Al procesar el pago, calcula la comisión correspondiente y genera un comprobante.

### CreadorPasarela

Es una clase abstracta que declara el método `crearPasarela()`, utilizado como Factory Method.

También contiene el método `obtenerPasarela(double monto)`, que realiza las siguientes acciones:

1. Crea la pasarela correspondiente.
2. Obtiene el monto mínimo permitido por esa pasarela.
3. Comprueba si el importe recibido alcanza el mínimo.
4. Si el monto es insuficiente, lanza una excepción `IllegalArgumentException`.
5. Si el monto es válido, devuelve la pasarela creada.

### Creadores concretos

Las clases `CreadorTarjeta`, `CreadorTransferencia` y `CreadorMonedero` implementan el método `crearPasarela()`.

Cada una devuelve una instancia de la pasarela correspondiente.

De esta manera, la creación de los objetos queda separada de su utilización.

### SelectorCreador

Es una clase encargada de seleccionar el creador según el medio de pago indicado en la orden.

El método estático `obtenerCreador(Orden orden)` analiza el medio de pago y devuelve el creador correspondiente.

Reconoce las siguientes opciones:

- `tarjeta`.
- `transferencia`.
- `monedero`.

La comparación no distingue entre mayúsculas y minúsculas.

Si el medio de pago no está soportado, lanza una excepción `IllegalArgumentException`.

### Orden

Representa una orden de pago y contiene los siguientes atributos:

- `cliente`: nombre del cliente.
- `monto`: importe de la operación.
- `medioPago`: medio elegido para realizar el pago.

También proporciona métodos getters para acceder a estos datos.

### ServicioPagos

Es la clase encargada de coordinar el procesamiento de las órdenes.

Su método `procesarOrden()` realiza tres acciones principales:

1. Obtiene el creador correspondiente mediante `SelectorCreador`.
2. Solicita la pasarela y verifica que el monto alcance el mínimo requerido.
3. Ejecuta el cobro y devuelve el comprobante generado.

Esta clase no conoce directamente las implementaciones concretas de las pasarelas.

### Comprobante

Representa el comprobante de una operación de pago.

Contiene:

- `numero`: identificador generado automáticamente.
- `medio`: nombre del medio de pago utilizado.
- `montoOriginal`: importe inicial de la operación.
- `comision`: comisión o recargo aplicado.

El número se genera utilizando un contador estático y el formato `COMP-0001`, incrementándose con cada nuevo comprobante.

El método `getTotal()` calcula el importe final sumando el monto original y la comisión.

El método `mostrar()` presenta los datos del comprobante en consola.

### Main

Es la clase principal del programa.

Crea un objeto `ServicioPagos` y define cuatro órdenes de prueba:

- Ana: pago de 20000 mediante tarjeta.
- Luis: pago de 50000 mediante transferencia.
- Sofía: pago de 5000 mediante monedero.
- Pedro: pago de 50 mediante tarjeta.

Luego recorre las órdenes, intenta procesar cada pago y muestra el comprobante correspondiente.

También utiliza un bloque `try-catch` para capturar las excepciones cuando una operación no cumple con las condiciones establecidas.

## 6. Aplicación del patrón Factory Method

El patrón se aplica mediante la siguiente secuencia:

1. Se define la interfaz `PasarelaPago`, que establece las operaciones comunes de los medios de pago.
2. Se implementan las pasarelas concretas para tarjeta, transferencia y monedero.
3. Se declara la clase abstracta `CreadorPasarela`, que define el método `crearPasarela()`.
4. Se implementan los creadores concretos para cada medio de pago.
5. La clase `SelectorCreador` determina qué creador corresponde según la orden recibida.
6. El servicio obtiene la pasarela mediante el creador seleccionado.
7. Se valida el monto mínimo y, si es correcto, se procesa el cobro.
8. Finalmente, se genera y muestra el comprobante.

Esta estructura permite incorporar nuevos medios de pago mediante nuevas implementaciones de la interfaz y sus respectivos creadores.

## 7. Ejecución del programa

Al ejecutar la clase `Main`, el sistema procesa cuatro órdenes.

**Primera operación: pago con tarjeta**

La orden pertenece a Ana, con un monto de 20000.

El sistema comprueba que supera el mínimo de 100, aplica un recargo del 5% y genera el comprobante.

**Segunda operación: pago mediante transferencia**

La orden pertenece a Luis, con un monto de 50000.

El sistema comprueba que supera el mínimo de 1000, aplica una comisión fija de 150 y genera el comprobante.

**Tercera operación: pago con monedero digital**

La orden pertenece a Sofía, con un monto de 5000.

El sistema comprueba que supera el mínimo de 10, aplica una comisión del 2% y genera el comprobante.

**Cuarta operación: pago con tarjeta con monto insuficiente**

La orden pertenece a Pedro, con un monto de 50.

Como el importe no alcanza el mínimo de 100 requerido para pagar con tarjeta, el sistema lanza una excepción y muestra el mensaje de error correspondiente.

## 8. Resultado esperado

La ejecución correcta del programa produce la siguiente salida en consola:

```text
Orden de Ana - medio: tarjeta
=== Comprobante COMP-0001 ===
Medio: Tarjeta de crédito
Monto: 20000.0 | Comisión: 1000.0 | Total: 21000.0
Orden de Luis - medio: transferencia
=== Comprobante COMP-0002 ===
Medio: Transferencia bancaria
Monto: 50000.0 | Comisión: 150.0 | Total: 50150.0
Orden de Sofía - medio: monedero
=== Comprobante COMP-0003 ===
Medio: Monedero digital
Monto: 5000.0 | Comisión: 100.0 | Total: 5100.0
Orden de Pedro - medio: tarjeta
Error: El monto 50.0 no alcanza el mínimo de Tarjeta de crédito (100.0)
```

El resultado demuestra que el sistema puede procesar diferentes medios de pago, aplicar sus respectivas comisiones y validar los montos mínimos antes de realizar las operaciones.

## 9. Conclusión

Mediante este ejercicio se implementó el patrón Factory Method para desarrollar un sistema de procesamiento de pagos con diferentes medios de cobro.

La utilización de una interfaz común y de creadores concretos permite separar la creación de las pasarelas de la lógica principal del servicio.

Además, se incorporaron reglas específicas para cada medio de pago, validaciones de montos mínimos y generación automática de comprobantes.

Esta organización facilita la incorporación de nuevos medios de pago y permite mantener una estructura flexible y organizada.

## 10. Captura de ejecución

A continuación, se muestra la captura del resultado del ejercicio ejecutado en consola.

![Captura de ejecución del Ejercicio 3.E1.06](Compilado.3.E1.06.png)