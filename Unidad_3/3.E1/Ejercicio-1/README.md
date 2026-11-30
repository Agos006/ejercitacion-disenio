# Ejercicio 3.E1.01 — Creación de documentos mediante Factory Method

## 1. Descripción del ejercicio

Este ejercicio implementa el patrón de diseño **Factory Method**, que permite crear diferentes tipos de documentos sin que la clase cliente tenga que conocer directamente las clases concretas que los implementan.

El programa permite crear y abrir dos tipos de documentos: uno de texto plano, con extensión `.txt`, y otro enriquecido, con extensión `.rtf`.

## 2. Objetivo

El objetivo es aplicar el patrón Factory Method para separar el proceso de creación de objetos de su utilización.

De esta manera, el código cliente trabaja con una abstracción común (`Documento`) y puede utilizar distintos tipos de documentos sin depender directamente de sus implementaciones concretas.

## 3. Patrón de diseño utilizado

**Factory Method (Método de Fábrica)**

Este patrón define un método abstracto para crear objetos, dejando que las subclases decidan qué tipo concreto de objeto se instancia.

En este ejercicio:

- `CreadorDocumento` define el método de creación.
- `CreadorTextoPlano` crea documentos de texto plano.
- `CreadorEnriquecido` crea documentos enriquecidos.
- `Documento` establece la interfaz común para los documentos.

## 4. Estructura del proyecto

El ejercicio está compuesto por las siguientes clases e interfaces:

| Archivo | Responsabilidad |
|---|---|
| `Documento.java` | Define la interfaz común para los documentos. |
| `DocumentoTextoPlano.java` | Implementa un documento de texto plano. |
| `DocumentoEnriquecido.java` | Implementa un documento enriquecido. |
| `CreadorDocumento.java` | Define la clase creadora abstracta y el método de creación. |
| `CreadorTextoPlano.java` | Crea objetos de tipo `DocumentoTextoPlano`. |
| `CreadorEnriquecido.java` | Crea objetos de tipo `DocumentoEnriquecido`. |
| `Main.java` | Ejecuta el programa y prueba la creación y apertura de los documentos. |

## 5. Funcionamiento de las clases principales

### Documento

Es una interfaz que establece el método `abrir()`. Los distintos tipos de documentos implementan este método según su propia funcionalidad.

### DocumentoTextoPlano

Implementa la interfaz `Documento` y define el método `abrir()`, que muestra un mensaje indicando que se está abriendo un documento de texto plano con extensión `.txt`.

### DocumentoEnriquecido

También implementa la interfaz `Documento`. Su método `abrir()` muestra un mensaje indicando que se está abriendo un documento enriquecido con extensión `.rtf`, que permite utilizar formato y estilos.

### CreadorDocumento

Es una clase abstracta que declara el método `crearDocumento()`, encargado de crear un documento.

También contiene el método `nuevoDocumento()`, que utiliza el método de creación y luego abre el documento obtenido.

### CreadorTextoPlano

Hereda de `CreadorDocumento` y redefine el método `crearDocumento()` para devolver una instancia de `DocumentoTextoPlano`.

### CreadorEnriquecido

Hereda de `CreadorDocumento` y redefine el método `crearDocumento()` para devolver una instancia de `DocumentoEnriquecido`.

## 6. Aplicación del patrón Factory Method

El patrón se aplica mediante la separación entre los productos y los creadores.

Los productos son los distintos tipos de documentos que implementan la interfaz `Documento`.

Los creadores son las clases que heredan de `CreadorDocumento` y deciden qué tipo de documento construir.

Esto permite que el código cliente utilice una referencia de tipo `Documento` sin necesitar conocer la clase concreta que se encuentra detrás de ella.

## 7. Desarrollo y ejecución

La ejecución se encuentra en la clase `Main`.

Primero se declara una variable de tipo `CreadorDocumento`. Luego se le asigna un creador de documentos de texto plano y se utiliza su método `crearDocumento()` para obtener el documento correspondiente.

Después se llama al método `abrir()`.

A continuación, se repite el procedimiento utilizando `CreadorEnriquecido`, que genera un documento enriquecido.

De esta manera, el programa demuestra que ambos tipos de documentos pueden utilizarse mediante la misma abstracción.

## 8. Resultado esperado

Al ejecutar el programa, se muestran los siguientes mensajes en consola:

```text
Abriendo documento de texto plano (.txt)
Abriendo documento enriquecido (.rtf) con formato y estilos
```

El resultado confirma que cada creador genera el tipo de documento correspondiente y que ambos objetos pueden utilizar el método `abrir()` definido en la interfaz común.

## 9. Conclusión

La implementación permite comprender cómo funciona el patrón Factory Method y cómo facilita la creación de diferentes objetos sin acoplar el código cliente a sus clases concretas.

El uso de una interfaz común y de creadores especializados permite organizar mejor el código y facilita la incorporación de nuevos tipos de documentos mediante nuevas implementaciones, sin necesidad de modificar las clases existentes que representan los otros tipos de documentos.

## 10. Captura de ejecución

A continuación, se muestra la captura del resultado del ejercicio ejecutado en consola.

![Captura de ejecución del Ejercicio 3.E1.01](Compilado.3.E1.01.png)