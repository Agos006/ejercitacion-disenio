# Ejercicio 3.E1.02 — Creación de conexiones a diferentes motores de bases de datos

## 1. Descripción del ejercicio

Este ejercicio implementa el patrón de diseño **Factory Method** para crear conexiones a diferentes motores de bases de datos.

El programa permite trabajar con dos motores: SQLite y PostgreSQL. La selección del motor se realiza mediante un parámetro de configuración, y cada creador se encarga de construir el tipo de conexión correspondiente.

De esta manera, el servicio que utiliza las conexiones no necesita conocer los detalles específicos de cada motor.

## 2. Objetivo

El objetivo es aplicar el patrón Factory Method para separar la creación de las conexiones de la lógica que las utiliza.

Se busca que el sistema pueda trabajar con diferentes motores de bases de datos mediante una interfaz común, evitando que el servicio dependa directamente de las clases concretas.

## 3. Patrón de diseño utilizado

**Factory Method (Método de Fábrica)**

Este patrón permite definir un método para crear objetos y delegar en las subclases la decisión sobre qué implementación concreta se debe utilizar.

En este ejercicio:

- `Conexion` define las operaciones comunes.
- `ConexionSQLite` implementa la conexión para SQLite.
- `ConexionPostgreSQL` implementa la conexión para PostgreSQL.
- `CreadorConexion` declara el método de creación.
- `CreadorSQLite` y `CreadorPostgreSQL` crean las conexiones correspondientes.

## 4. Estructura del proyecto

El ejercicio está compuesto por los siguientes archivos:

| Archivo | Responsabilidad |
|---|---|
| `Conexion.java` | Define la interfaz común para las conexiones. |
| `ConexionSQLite.java` | Implementa las operaciones de conexión para SQLite. |
| `ConexionPostgreSQL.java` | Implementa las operaciones de conexión para PostgreSQL. |
| `CreadorConexion.java` | Define la clase creadora abstracta. |
| `CreadorSQLite.java` | Crea conexiones de tipo SQLite. |
| `CreadorPostgreSQL.java` | Crea conexiones de tipo PostgreSQL. |
| `SelectorCreador.java` | Selecciona el creador según el motor indicado. |
| `ServicioConsultas.java` | Utiliza las conexiones para realizar una prueba. |
| `Main.java` | Ejecuta el programa y prueba ambos motores. |

## 5. Funcionamiento de las clases principales

### Conexion

Es una interfaz que establece tres operaciones comunes:

- `conectar()`: inicia la conexión.
- `ejecutarConsultaDePrueba()`: ejecuta una consulta de prueba.
- `cerrar()`: cierra la conexión.

### ConexionSQLite

Implementa la interfaz `Conexion`. Recibe la ruta del archivo de la base de datos y muestra los mensajes correspondientes a la conexión con SQLite.

En este ejercicio utiliza el archivo `datos.db` y ejecuta una consulta de prueba `SELECT 1`.

### ConexionPostgreSQL

También implementa la interfaz `Conexion`. Recibe el host, el puerto y el nombre de la base de datos.

El creador configura los siguientes valores:

- Host: `localhost`.
- Puerto: `5432`.
- Base de datos: `mi_base`.

Su consulta de prueba es `SELECT version()`.

### CreadorConexion

Es una clase abstracta que declara el método `crearConexion()`. Las clases que heredan de ella implementan este método para construir una conexión específica.

### CreadorSQLite

Hereda de `CreadorConexion` y redefine `crearConexion()` para devolver una instancia de `ConexionSQLite`, configurada con el archivo `datos.db`.

### CreadorPostgreSQL

Hereda de `CreadorConexion` y redefine `crearConexion()` para devolver una instancia de `ConexionPostgreSQL` con los parámetros establecidos.

### SelectorCreador

Centraliza la selección del creador según el motor recibido.

Si el parámetro es `sqlite`, devuelve un `CreadorSQLite`. Si es `postgresql`, devuelve un `CreadorPostgreSQL`.

La comparación no distingue entre mayúsculas y minúsculas. Si se recibe un motor no soportado, lanza una excepción `IllegalArgumentException`.

### ServicioConsultas

Contiene la lógica para probar una conexión. Recibe un objeto de tipo `CreadorConexion` mediante su constructor.

El servicio crea la conexión y ejecuta, en orden, los métodos `conectar()`, `ejecutarConsultaDePrueba()` y `cerrar()`.

No necesita conocer si está utilizando SQLite o PostgreSQL.

## 6. Aplicación del patrón Factory Method

El patrón se aplica mediante la separación entre los creadores y los productos.

Los productos son las conexiones concretas, que comparten la interfaz `Conexion`.

Los creadores son las clases que heredan de `CreadorConexion` y deciden qué conexión construir.

Por otra parte, `SelectorCreador` concentra la elección del creador según el motor configurado.

Esto permite que `ServicioConsultas` trabaje con las abstracciones y no dependa directamente de las implementaciones concretas de cada motor.

## 7. Desarrollo y ejecución

La ejecución se encuentra en la clase `Main`.

Primero se establece el motor configurado como `sqlite`. Luego, mediante `SelectorCreador.obtenerCreador()`, se obtiene el creador correspondiente.

Ese creador se pasa al constructor de `ServicioConsultas`, que realiza la prueba de conexión.

Después, el programa cambia el parámetro a `postgresql`, obtiene el nuevo creador y vuelve a ejecutar el servicio.

Así se demuestra que es posible cambiar el motor utilizado modificando únicamente el parámetro de configuración.

## 8. Resultado esperado

Al ejecutar el programa, se muestran mensajes similares a los siguientes:

```text
Conectando a SQLite usando el archivo: datos.db
[SQLite] Ejecutando: SELECT 1
Cerrando conexión con SQLite
-----
Conectando a PostgreSQL en localhost:5432/mi_base
[PostgreSQL] Ejecutando: SELECT version()
Cerrando conexión con PostgreSQL
```

El resultado confirma que el programa selecciona correctamente los creadores y ejecuta las operaciones correspondientes para cada tipo de conexión.

**Importante:** las implementaciones de este ejercicio muestran mensajes en consola para simular las operaciones. No realizan una conexión real con motores de bases de datos.

## 9. Conclusión

La implementación permite comprender cómo aplicar el patrón Factory Method en un escenario donde se necesita trabajar con diferentes motores de bases de datos.

La separación entre interfaces, creadores y conexiones concretas facilita el mantenimiento y permite incorporar nuevas implementaciones sin modificar la lógica principal del servicio.

Además, el uso de `SelectorCreador` permite centralizar la decisión sobre qué tipo de conexión utilizar, manteniendo a `ServicioConsultas` independiente de los detalles de cada motor.

## 10. Captura de ejecución

A continuación, se muestra la captura del resultado del ejercicio ejecutado en consola.

![Captura de ejecución del Ejercicio 3.E1.02](Compilado.3.E1.02.png)