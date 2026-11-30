# Ejercicio 3.E1.04 — Exportación de reportes mediante Factory Method

## 1. Descripción del ejercicio

El ejercicio consiste en desarrollar un sistema que permita generar reportes y exportarlos en diferentes formatos, específicamente PDF y CSV.

Para resolverlo se utiliza el patrón de diseño creacional **Factory Method**, que permite separar la creación de los exportadores de la lógica encargada de generar los reportes.

Además, se incorporan validaciones generales y específicas para cada formato, con el objetivo de comprobar que los datos sean correctos antes de realizar la exportación.

## 2. Objetivo

Aplicar el patrón Factory Method para crear diferentes tipos de exportadores, manteniendo separada la lógica de creación de objetos de la lógica de validación y exportación.

Se busca:

- Definir una interfaz común para los exportadores.
- Implementar exportadores para PDF y CSV.
- Crear clases específicas encargadas de construir cada exportador.
- Validar los datos generales del reporte.
- Aplicar reglas de validación propias de cada formato.
- Evitar que la clase creadora dependa directamente de las implementaciones concretas.

## 3. Patrón de diseño utilizado: Factory Method

El patrón **Factory Method** permite delegar la creación de objetos a diferentes clases creadoras.

En este ejercicio, la clase abstracta `CreadorExportador` declara el método `crearExportador()`, que es implementado por las clases `CreadorPDF` y `CreadorCSV`.

Cada creador devuelve un objeto diferente, pero ambos trabajan mediante la interfaz común `Exportador`.

De esta manera, el sistema puede generar reportes en distintos formatos sin modificar la estructura principal del proceso.

También se utiliza un método que organiza los pasos de validación y exportación, manteniendo una secuencia común para los diferentes formatos.

## 4. Estructura del proyecto

El proyecto está compuesto por los siguientes archivos:

| Archivo | Responsabilidad |
|---|---|
| `Exportador.java` | Define la interfaz común para los exportadores. |
| `ExportadorPDF.java` | Implementa la validación y exportación de reportes en formato PDF. |
| `ExportadorCSV.java` | Implementa la validación y exportación de reportes en formato CSV. |
| `CreadorExportador.java` | Clase abstracta que declara el Factory Method y organiza el proceso de generación del reporte. |
| `CreadorPDF.java` | Crea objetos de tipo `ExportadorPDF`. |
| `CreadorCSV.java` | Crea objetos de tipo `ExportadorCSV`. |
| `Reporte.java` | Representa el reporte, su título, encabezados y filas de datos. |
| `Main.java` | Contiene el punto de entrada y ejecuta las pruebas del sistema. |

## 5. Funcionamiento de las clases principales

### Interfaz Exportador

La interfaz `Exportador` establece dos métodos:

- `validar(Reporte reporte)`: comprueba si los datos del reporte cumplen las condiciones del formato.
- `exportar(Reporte reporte)`: realiza la exportación del reporte.

Ambos métodos deben ser implementados por los exportadores concretos.

### ExportadorPDF

Implementa la interfaz `Exportador` y se encarga de validar y representar el reporte en formato PDF.

Sus validaciones específicas son:

- Comprobar que el reporte tenga un título.
- Verificar que cada fila tenga la misma cantidad de columnas que los encabezados.
- Comprobar que el último campo de cada fila, correspondiente al monto, sea numérico.

Si los datos son válidos, muestra el título, los encabezados y las filas del reporte en consola.

### ExportadorCSV

También implementa la interfaz `Exportador`, pero aplica las reglas correspondientes al formato CSV.

Sus validaciones específicas son:

- Verificar que cada fila tenga la misma cantidad de columnas que los encabezados.
- Comprobar que los campos no contengan comas, ya que podrían alterar la separación de las columnas.
- Verificar que el último campo de cada fila sea un número.

Si las validaciones son correctas, muestra los encabezados y las filas separados por comas.

### CreadorExportador

Es una clase abstracta que declara el método `crearExportador()`, utilizado como Factory Method.

También contiene el método `generarReporte(Reporte reporte)`, que organiza el proceso de generación mediante los siguientes pasos:

1. Realiza una validación básica del reporte.
2. Crea el exportador correspondiente mediante el Factory Method.
3. Ejecuta las validaciones específicas del formato.
4. Si los datos son válidos, realiza la exportación.
5. Si alguna validación falla, muestra un mensaje indicando que el reporte no pudo exportarse.

La validación básica comprueba que el reporte no sea nulo, que tenga encabezados y que contenga al menos una fila.

### CreadorPDF y CreadorCSV

Son las clases creadoras concretas.

- `CreadorPDF` implementa `crearExportador()` y devuelve una instancia de `ExportadorPDF`.
- `CreadorCSV` implementa `crearExportador()` y devuelve una instancia de `ExportadorCSV`.

Cada clase decide qué tipo de exportador debe crearse.

### Reporte

La clase `Reporte` representa la información que se desea exportar.

Contiene:

- `titulo`: nombre o título del reporte.
- `encabezados`: arreglo con los nombres de las columnas.
- `filas`: lista que almacena los datos del reporte.

También proporciona el método `agregarFila()`, que permite incorporar nuevas filas de información, y métodos getters para acceder a sus atributos.

### Main

Es la clase principal del programa.

Se encarga de crear un reporte con información mensual y probar su exportación en PDF y CSV.

También crea un segundo reporte con un monto inválido para comprobar el funcionamiento de las validaciones.

## 6. Aplicación del patrón Factory Method

El patrón se aplica mediante la siguiente secuencia:

1. Se define la interfaz `Exportador`, que establece los métodos comunes de validación y exportación.
2. Se implementan los exportadores concretos `ExportadorPDF` y `ExportadorCSV`.
3. Se declara la clase abstracta `CreadorExportador`, que define el método `crearExportador()`.
4. Se implementan los creadores concretos `CreadorPDF` y `CreadorCSV`.
5. El método `generarReporte()` solicita la creación del exportador correspondiente.
6. El exportador creado valida los datos y, si son correctos, realiza la exportación.

Así, el proceso general se mantiene organizado y cada formato conserva sus propias reglas de validación y exportación.

## 7. Ejecución del programa

Al ejecutar la clase `Main`, se realizan tres pruebas:

**Primera prueba: exportación a PDF**

Se crea un reporte titulado `Informe mensual - Octubre`, con los siguientes datos:

- Ventas: 150000.50
- Compras: 90000
- Impuestos: 25000.75

El sistema valida los datos y muestra el reporte en formato PDF.

**Segunda prueba: exportación a CSV**

Se utiliza el mismo reporte, pero esta vez mediante el creador CSV.

El sistema realiza las validaciones correspondientes y muestra los datos separados por comas.

**Tercera prueba: reporte con datos inválidos**

Se crea un reporte con un monto cuyo valor es `abc`.

Al intentar exportarlo a CSV, la validación detecta que el monto no es numérico y rechaza la exportación.

## 8. Resultado esperado

La ejecución correcta del programa produce la siguiente salida en consola:

```text
=== Exportando a PDF ===
[PDF] ===== Informe mensual - Octubre =====
[PDF] Concepto | Monto
[PDF] Ventas | 150000.50
[PDF] Compras | 90000
[PDF] Impuestos | 25000.75
=== Exportando a CSV ===
[CSV] Concepto,Monto
[CSV] Ventas,150000.50
[CSV] Compras,90000
[CSV] Impuestos,25000.75
=== Reporte con datos inválidos ===
[CSV] Validación fallida: el monto 'abc' no es un número
No se exportó el reporte: los datos no son válidos
```

El resultado demuestra que el sistema puede generar reportes utilizando diferentes formatos y detectar datos incorrectos antes de realizar la exportación.

**Nota:** La exportación se representa mediante mensajes en consola. El código no genera archivos PDF ni CSV reales.

## 9. Conclusión

Mediante este ejercicio se implementó el patrón Factory Method para desarrollar un sistema flexible de exportación de reportes.

La utilización de una interfaz común permite trabajar con diferentes formatos, mientras que los creadores concretos se encargan de instanciar el exportador correspondiente.

Además, se incorporaron validaciones generales y específicas que permiten controlar la información antes de exportarla.

Esta organización facilita la incorporación de nuevos formatos de exportación sin modificar la lógica principal del sistema.

## 10. Captura de ejecución

A continuación, se muestra la captura del resultado del ejercicio ejecutado en consola.

![Captura de ejecución del Ejercicio 3.E1.4](Compilado.3.E1.4.png)