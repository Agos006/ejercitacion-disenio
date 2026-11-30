# Ejercicio 3.E1.03 — Sistema de notificaciones mediante Factory Method

## 1. Descripción del ejercicio

El ejercicio consiste en desarrollar un sistema de notificaciones que permita enviar mensajes mediante diferentes canales de comunicación: correo electrónico y SMS.

Para resolverlo se utiliza el patrón de diseño creacional **Factory Method**, que permite delegar la creación de los objetos a distintas clases creadoras.

De esta manera, el servicio encargado de enviar las alertas no necesita conocer los detalles de cada tipo de notificación, sino que trabaja mediante una interfaz común.

## 2. Objetivo

Aplicar el patrón Factory Method para crear diferentes tipos de notificaciones, evitando que la clase encargada de enviar las alertas dependa directamente de las clases concretas.

Se busca:

- Definir una interfaz común para las notificaciones.
- Implementar diferentes tipos de notificaciones.
- Crear clases específicas encargadas de construir cada tipo de objeto.
- Separar la creación de los objetos de su utilización.
- Permitir incorporar nuevos canales de notificación sin modificar la lógica principal del servicio.

## 3. Patrón de diseño utilizado: Factory Method

El patrón **Factory Method** define un método de creación que permite que las subclases decidan qué tipo de objeto concreto instanciar.

En este ejercicio, la clase abstracta `CreadorNotificacion` declara el método `crearNotificacion()`, mientras que las clases `CreadorEmail` y `CreadorSMS` implementan ese método para crear sus respectivos objetos.

Así, el servicio puede trabajar con cualquier notificación que implemente la interfaz `Notificacion`, sin depender de una implementación específica.

## 4. Estructura del proyecto

El proyecto está compuesto por los siguientes archivos:

| Archivo | Responsabilidad |
|---|---|
| `Notificacion.java` | Define la interfaz común para todas las notificaciones. |
| `NotificacionEmail.java` | Implementa el envío de notificaciones por correo electrónico. |
| `NotificacionSMS.java` | Implementa el envío de notificaciones por SMS. |
| `CreadorNotificacion.java` | Clase abstracta que declara el método de creación. |
| `CreadorEmail.java` | Crea objetos de tipo `NotificacionEmail`. |
| `CreadorSMS.java` | Crea objetos de tipo `NotificacionSMS`. |
| `ServicioAlertas.java` | Utiliza el creador recibido para generar y enviar notificaciones. |
| `Main.java` | Contiene el punto de entrada y ejecuta los ejemplos. |

## 5. Funcionamiento de las clases principales

### Interfaz Notificacion

La interfaz `Notificacion` establece el método `enviar(String mensaje)`, que deben implementar todos los tipos de notificaciones.

Esto permite que las distintas clases compartan una misma estructura de comportamiento.

### NotificacionEmail

Implementa la interfaz `Notificacion` y define el comportamiento para enviar un mensaje por correo electrónico.

Al ejecutar el método `enviar()`, muestra en consola el mensaje correspondiente.

### NotificacionSMS

También implementa la interfaz `Notificacion`, pero representa el envío de mensajes mediante SMS.

Su implementación muestra en consola el mensaje enviado por este canal.

### CreadorNotificacion

Es una clase abstracta que declara el método `crearNotificacion()`.

Este método funciona como Factory Method, ya que las clases concretas se encargan de decidir qué objeto crear.

### CreadorEmail y CreadorSMS

Son las clases creadoras concretas.

- `CreadorEmail` implementa `crearNotificacion()` y devuelve una instancia de `NotificacionEmail`.
- `CreadorSMS` implementa `crearNotificacion()` y devuelve una instancia de `NotificacionSMS`.

### ServicioAlertas

Es la clase encargada de utilizar las notificaciones.

Recibe un objeto de tipo `CreadorNotificacion` mediante su constructor. Cuando se ejecuta `enviarAlerta()`, solicita la creación de una notificación y luego utiliza el método `enviar()` para transmitir el mensaje.

De esta manera, el servicio no necesita conocer si está trabajando con correo electrónico o SMS.

### Main

Es la clase principal del programa.

Crea dos servicios de alertas: uno utilizando `CreadorEmail` y otro utilizando `CreadorSMS`.

Luego ejecuta el envío de un mensaje para cada canal.

## 6. Aplicación del patrón Factory Method

El patrón se aplica mediante la siguiente secuencia:

1. Se define la interfaz `Notificacion`, que establece el método común `enviar()`.
2. Se implementan las clases concretas `NotificacionEmail` y `NotificacionSMS`.
3. Se declara la clase abstracta `CreadorNotificacion`, que contiene el método `crearNotificacion()`.
4. Se implementan los creadores concretos `CreadorEmail` y `CreadorSMS`.
5. El `ServicioAlertas` recibe un creador y solicita la creación de una notificación.
6. Finalmente, utiliza el objeto creado para enviar el mensaje.

Esto permite cambiar el tipo de notificación utilizado sin modificar la lógica interna del servicio.

## 7. Ejecución del programa

Al ejecutar la clase `Main`, se crean dos instancias de `ServicioAlertas`.

La primera utiliza `CreadorEmail` para generar una notificación por correo electrónico y enviar el mensaje:

`Tu factura ya está disponible`

La segunda utiliza `CreadorSMS` para generar una notificación por SMS y enviar el mensaje:

`Tu código de verificación es 4821`

Ambos mensajes se muestran en la consola.

## 8. Resultado esperado

La ejecución correcta del programa produce la siguiente salida:

```text
Enviando correo electrónico: Tu factura ya está disponible
Enviando SMS: Tu código de verificación es 4821
```

El resultado demuestra que el sistema puede crear y utilizar diferentes tipos de notificaciones mediante el mismo servicio, delegando la creación de los objetos a sus respectivos creadores.

**Nota:** El ejercicio representa el envío de notificaciones mediante mensajes en consola. No realiza envíos reales de correos electrónicos ni de mensajes SMS.

## 9. Conclusión

Mediante este ejercicio se implementó el patrón Factory Method para desarrollar un sistema de notificaciones flexible y organizado.

La creación de los objetos se encuentra separada de su utilización, lo que permite que `ServicioAlertas` trabaje con diferentes tipos de notificaciones sin depender de sus clases concretas.

La utilización de una interfaz común y de creadores específicos facilita la incorporación de nuevos canales de comunicación, manteniendo una estructura extensible y de bajo acoplamiento.

## 10. Captura de ejecución

A continuación, se muestra la captura del resultado del ejercicio ejecutado en consola.

![Captura de ejecución del Ejercicio 3.E1.03](Compilado.3.E1.03.png)