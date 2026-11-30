# Ejercicio 3.E1.07 — Creación de interfaces gráficas mediante Abstract Factory

## 1. Descripción del ejercicio

El ejercicio consiste en desarrollar un sistema que permita crear componentes de una interfaz gráfica utilizando diferentes estilos visuales.

Se implementan dos temas:

- **Escritorio oscuro:** utiliza botones con fondo gris oscuro, texto claro y bordes rectos, junto con campos de texto de fondo negro y texto blanco.
- **Móvil minimalista:** utiliza botones con fondo blanco, esquinas redondeadas y campos de texto con una línea inferior.

El objetivo es que los componentes de cada interfaz mantengan una apariencia coherente, sin mezclar elementos de diferentes estilos.

## 2. Objetivo

Aplicar el patrón de diseño **Abstract Factory**, permitiendo crear familias de objetos relacionados sin especificar sus clases concretas.

En este caso, cada fábrica se encarga de crear los componentes correspondientes a un mismo estilo visual.

De esta manera, el formulario no necesita conocer las clases específicas de los botones ni de los campos de texto, sino que trabaja mediante interfaces.

## 3. Patrón de diseño utilizado: Abstract Factory

El patrón **Abstract Factory (Fábrica Abstracta)** proporciona una interfaz para crear familias de objetos relacionados sin indicar sus clases concretas.

En este ejercicio, se utiliza para crear dos familias de componentes:

- Familia de escritorio oscuro: botón y campo de texto con estilo oscuro.
- Familia móvil minimalista: botón y campo de texto con estilo minimalista.

Cada fábrica concreta produce los componentes de su propia familia.

Esto permite cambiar el estilo completo de la interfaz sin modificar la estructura del formulario.

## 4. Estructura del proyecto

El proyecto está compuesto por las siguientes clases e interfaces:

| Archivo | Responsabilidad |
|---|---|
| `Componente.java` | Define el contrato común de renderizado para los componentes. |
| `Boton.java` | Define las operaciones que debe implementar un botón. |
| `CampoTexto.java` | Define las operaciones que debe implementar un campo de texto. |
| `BotonEscritorioOscuro.java` | Implementa un botón con el estilo de escritorio oscuro. |
| `BotonMovilMinimalista.java` | Implementa un botón con el estilo móvil minimalista. |
| `CampoTextoEscritorioOscuro.java` | Implementa un campo de texto con el estilo de escritorio oscuro. |
| `CampoTextoMovilMinimalista.java` | Implementa un campo de texto con el estilo móvil minimalista. |
| `CreadorComponentes.java` | Define la fábrica abstracta y sus métodos de creación. |
| `CreadorEscritorioOscuro.java` | Crea los componentes correspondientes al estilo de escritorio oscuro. |
| `CreadorMovilMinimalista.java` | Crea los componentes correspondientes al estilo móvil minimalista. |
| `Formulario.java` | Construye y utiliza el formulario mediante los componentes recibidos de una fábrica. |
| `Main.java` | Ejecuta el ejemplo utilizando los dos estilos visuales. |

## 5. Funcionamiento de las interfaces

### Componente

La interfaz `Componente` define el método:

- `renderizar()`: permite mostrar visualmente el componente mediante mensajes en consola.

Es el contrato común que deben cumplir todos los componentes gráficos.

### Boton

La interfaz `Boton` extiende `Componente` y agrega el método:

- `pulsar()`: representa la interacción del usuario con el botón.

### CampoTexto

La interfaz `CampoTexto` también extiende `Componente` y agrega el método:

- `escribir(String texto)`: permite representar el ingreso de información en el campo de texto.

## 6. Funcionamiento de las fábricas

### CreadorComponentes

Es la fábrica abstracta del sistema.

Define dos métodos abstractos:

- `crearBoton(String etiqueta)`: permite crear un botón.
- `crearCampoTexto(String sugerencia)`: permite crear un campo de texto.

Las fábricas concretas implementan estos métodos y determinan qué componentes crear.

### CreadorEscritorioOscuro

Implementa la fábrica abstracta y crea:

- `BotonEscritorioOscuro`.
- `CampoTextoEscritorioOscuro`.

### CreadorMovilMinimalista

Implementa la fábrica abstracta y crea:

- `BotonMovilMinimalista`.
- `CampoTextoMovilMinimalista`.

De esta manera, cada fábrica garantiza que los componentes creados pertenezcan a la misma familia visual.

## 7. Funcionamiento del formulario

La clase `Formulario` representa una pantalla de inicio de sesión.

Recibe un objeto de tipo `CreadorComponentes` mediante su constructor.

A partir de esa fábrica crea:

- Un campo de texto con la sugerencia "Usuario".
- Un botón con la etiqueta "Ingresar".

Además, contiene dos métodos:

- `mostrar()`: renderiza el campo de texto y el botón.
- `simularUso(String usuario)`: representa el ingreso de un nombre de usuario y la interacción con el botón.

El formulario trabaja con las interfaces `CampoTexto` y `Boton`, sin depender directamente de las implementaciones concretas.

## 8. Ejecución del programa

La ejecución comienza en la clase `Main`.

Primero, se crea un formulario utilizando `CreadorEscritorioOscuro`.

El formulario muestra sus componentes y simula el ingreso del usuario "carlos".

Luego, se crea otro formulario utilizando `CreadorMovilMinimalista` y se repite el procedimiento.

De esta manera, se demuestra cómo se puede cambiar la familia de componentes utilizada sin modificar la clase `Formulario`.

## 9. Resultado esperado

Al ejecutar el programa, se obtiene el siguiente resultado en consola:

```text
=== Tema escritorio oscuro ===
[Escritorio Oscuro] Campo de texto | Usuario | - fondo negro, texto blanco, borde gris
[Escritorio Oscuro] Botón [ Ingresar ] - fondo gris oscuro, texto claro, bordes rectos
[Escritorio Oscuro] Texto ingresado: carlos (cursor parpadeante)
[Escritorio Oscuro] Botón 'Ingresar' pulsado: se resalta en azul

=== Tema móvil minimalista ===
[Móvil Minimalista] Campo de texto Usuario ____ - fondo blanco, solo línea inferior
[Móvil Minimalista] Botón ( Ingresar ) - fondo blanco, esquinas redondeadas, sin bordes
[Móvil Minimalista] Texto ingresado: carlos (teclado en pantalla abierto)
[Móvil Minimalista] Botón 'Ingresar' tocado: efecto de onda suave
```

**Nota:** La representación de los componentes y sus interacciones se realiza mediante mensajes en consola. El ejercicio no implementa una interfaz gráfica real.

## 10. Captura de ejecución

A continuación, se muestra la captura del resultado del ejercicio ejecutado en consola.

![Captura de ejecución del Ejercicio 3.E1.07](Compilado.3.E1.07.png)