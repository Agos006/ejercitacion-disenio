# Ejercicio 3.E1.05 — Creación de personajes de videojuego mediante Factory Method

## 1. Descripción del ejercicio

El ejercicio consiste en desarrollar un sistema de creación de personajes para un videojuego, permitiendo generar diferentes clases de personajes: Guerrero, Mago y Arquero.

Cada personaje cuenta con características propias, como nombre, vida, ataque, defensa y un arma inicial.

Para resolverlo se utiliza el patrón de diseño creacional **Factory Method**, que permite delegar la creación de los personajes a diferentes clases creadoras.

De esta manera, la clase principal no necesita encargarse directamente de instanciar cada tipo de personaje ni de asignarle sus características iniciales.

## 2. Objetivo

Aplicar el patrón Factory Method para crear diferentes tipos de personajes, separando la lógica de creación de la utilización de los objetos.

Se busca:

- Definir una estructura común para los personajes.
- Implementar diferentes clases de personajes.
- Asignar estadísticas iniciales según el tipo de personaje.
- Crear clases específicas encargadas de construir cada personaje.
- Asignar un arma inicial a cada personaje.
- Evitar que la clase principal dependa directamente de las clases concretas.

## 3. Patrón de diseño utilizado: Factory Method

El patrón **Factory Method** permite delegar la creación de objetos a diferentes clases creadoras.

En este ejercicio, la clase abstracta `CreadorPersonaje` declara el método `crearPersonaje(String nombre)`.

Las clases `CreadorGuerrero`, `CreadorMago` y `CreadorArquero` implementan este método y deciden qué tipo de personaje crear.

Además, cada creador se encarga de asignarle el arma inicial correspondiente.

Así, la clase principal puede solicitar la creación de distintos personajes sin conocer los detalles internos de su construcción.

## 4. Estructura del proyecto

El proyecto está compuesto por los siguientes archivos:

| Archivo | Responsabilidad |
|---|---|
| `Personaje.java` | Clase abstracta que define las características y el comportamiento común de los personajes. |
| `Guerrero.java` | Implementa el tipo de personaje Guerrero. |
| `Mago.java` | Implementa el tipo de personaje Mago. |
| `Arquero.java` | Implementa el tipo de personaje Arquero. |
| `Arma.java` | Representa el arma de cada personaje, incluyendo su nombre y daño. |
| `CreadorPersonaje.java` | Clase abstracta que declara el método de creación de personajes. |
| `CreadorGuerrero.java` | Crea guerreros y les asigna su arma inicial. |
| `CreadorMago.java` | Crea magos y les asigna su arma inicial. |
| `CreadorArquero.java` | Crea arqueros y les asigna su arma inicial. |
| `Main.java` | Contiene el punto de entrada y ejecuta la creación de los personajes. |

## 5. Funcionamiento de las clases principales

### Personaje

Es una clase abstracta que contiene los atributos comunes de todos los personajes:

- `nombre`: identifica al personaje.
- `clase`: indica el tipo de personaje.
- `vida`: representa sus puntos de vida.
- `ataque`: representa su capacidad de ataque.
- `defensa`: representa su capacidad defensiva.
- `arma`: almacena el arma asignada.

También contiene el método `setArma()`, que permite establecer el arma del personaje, y el método `mostrarFicha()`, que muestra sus características en consola.

### Guerrero

Es una clase que hereda de `Personaje`.

Se caracteriza por tener una cantidad elevada de vida y defensa.

Sus estadísticas iniciales son:

- Vida: 120.
- Ataque: 15.
- Defensa: 20.

### Mago

Es una clase que hereda de `Personaje`.

Se caracteriza por tener un ataque elevado, pero menor cantidad de vida y defensa.

Sus estadísticas iniciales son:

- Vida: 70.
- Ataque: 30.
- Defensa: 8.

### Arquero

Es una clase que hereda de `Personaje`.

Presenta estadísticas equilibradas entre vida, ataque y defensa.

Sus estadísticas iniciales son:

- Vida: 90.
- Ataque: 22.
- Defensa: 12.

### Arma

La clase `Arma` representa el arma que utiliza cada personaje.

Contiene dos atributos:

- `nombre`: indica el nombre del arma.
- `danio`: representa el daño que produce.

También proporciona métodos getters para acceder a esos valores.

### CreadorPersonaje

Es una clase abstracta que declara el método:

`crearPersonaje(String nombre)`

Este método funciona como Factory Method, ya que las clases concretas se encargan de decidir qué tipo de personaje crear.

### CreadorGuerrero, CreadorMago y CreadorArquero

Son las clases creadoras concretas.

Cada una implementa el método `crearPersonaje()` y realiza dos acciones:

1. Crea una instancia del tipo de personaje correspondiente.
2. Le asigna su arma inicial mediante el método `setArma()`.

Las armas asignadas son:

| Personaje | Arma inicial | Daño del arma |
|---|---|---|
| Guerrero | Espada de hierro | 18 |
| Mago | Bastón arcano | 25 |
| Arquero | Arco largo | 20 |

### Main

Es la clase principal del programa.

Se encarga de seleccionar los creadores y solicitar la creación de tres personajes:

- Guerrero llamado Thorin.
- Mago llamado Merlina.
- Arquero llamado Legolas.

Luego muestra la ficha de cada personaje mediante el método `mostrarFicha()`.

La clase principal utiliza la referencia de tipo `CreadorPersonaje` para trabajar con los diferentes creadores sin instanciar directamente las clases concretas de personajes.

## 6. Aplicación del patrón Factory Method

El patrón se aplica mediante la siguiente secuencia:

1. Se define la clase abstracta `Personaje`, que establece las características comunes.
2. Se implementan las clases concretas `Guerrero`, `Mago` y `Arquero`.
3. Se declara la clase abstracta `CreadorPersonaje`, que define el método `crearPersonaje()`.
4. Se implementan los creadores concretos para cada tipo de personaje.
5. Cada creador instancia el personaje correspondiente y le asigna su arma inicial.
6. La clase `Main` selecciona el creador y solicita la creación del personaje.
7. Finalmente, se muestra la ficha de cada personaje en consola.

De esta manera, la responsabilidad de crear los personajes queda separada de la lógica principal del programa.

## 7. Ejecución del programa

Al ejecutar la clase `Main`, el sistema realiza tres creaciones de personajes.

Primero, utiliza `CreadorGuerrero` para crear a Thorin, asignándole las estadísticas correspondientes a un Guerrero y una espada de hierro.

Luego, utiliza `CreadorMago` para crear a Merlina, asignándole las estadísticas de un Mago y un bastón arcano.

Por último, utiliza `CreadorArquero` para crear a Legolas, asignándole las estadísticas de un Arquero y un arco largo.

Después de cada creación, se ejecuta el método `mostrarFicha()`, que presenta la información del personaje y su arma.

## 8. Resultado esperado

La ejecución correcta del programa produce la siguiente salida en consola:

```text
=== Thorin (Guerrero) ===
Vida: 120 | Ataque: 15 | Defensa: 20
Arma: Espada de hierro (daño 18)
=== Merlina (Mago) ===
Vida: 70 | Ataque: 30 | Defensa: 8
Arma: Bastón arcano (daño 25)
=== Legolas (Arquero) ===
Vida: 90 | Ataque: 22 | Defensa: 12
Arma: Arco largo (daño 20)
```

El resultado demuestra que el sistema puede crear diferentes tipos de personajes, asignarles sus características y proporcionarles un arma inicial utilizando sus respectivos creadores.

## 9. Conclusión

Mediante este ejercicio se implementó el patrón Factory Method para desarrollar un sistema de creación de personajes de videojuego.

La utilización de una clase creadora abstracta y de creadores concretos permite separar la construcción de los personajes de su utilización.

Además, cada tipo de personaje cuenta con estadísticas y armas propias, mientras que la clase principal trabaja con una estructura común.

Esta organización facilita la incorporación de nuevos tipos de personajes sin modificar la lógica principal del programa.

## 10. Captura de ejecución

A continuación, se muestra la captura del resultado del ejercicio ejecutado en consola.

![Captura de ejecución del Ejercicio 3.E1.05](Compilado.3.E1.05.png)