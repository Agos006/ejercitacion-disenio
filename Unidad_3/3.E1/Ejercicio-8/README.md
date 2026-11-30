# 3.E1.08 – Refactorización de un sistema de compresión mediante Factory Method

## 1. Objetivo del ejercicio
Refactorizar un sistema que seleccionaba compresores mediante condicionales para aplicar el patrón Factory Method.

## 2. Planteamiento del problema
La versión inicial (`Antes`) contiene un servicio que decide qué compresor crear según el formato. Esto acopla la lógica de selección con el servicio y obliga a modificarlo cuando se incorpora un nuevo formato.

## 3. Solución propuesta
La versión `Despues` incorpora un creador abstracto (`CreadorCompresor`) y creadores concretos para ZIP, TAR y GZ. `ServicioCompresion` recibe un creador y trabaja con la abstracción `Compresor`.

## 4. Estructura del ejercicio
- `src/Antes/`: implementación original basada en selección condicional.
- `src/Despues/`: implementación refactorizada con Factory Method.
- `src/Main.java`: ejecuta los tres formatos mediante los creadores refactorizados.

## 5. Funcionamiento del programa
El programa selecciona un creador para cada formato, construye el servicio y solicita la compresión del archivo `documento.txt`.

## 6. Resultado esperado
```text
=== Compresión ZIP ===
Comprimiendo 'documento.txt' en formato ZIP

=== Compresión TAR ===
Comprimiendo 'documento.txt' en formato TAR

=== Compresión GZ ===
Comprimiendo 'documento.txt' en formato GZ
```

## 7. Conceptos aplicados
- Factory Method.
- Refactorización de condicionales.
- Polimorfismo y abstracción.
- Separación de responsabilidades y menor acoplamiento.

## 8. Consideraciones
La compresión se simula mediante mensajes en consola. El ejercicio no genera archivos comprimidos reales.

## 9. Cómo ejecutar en IntelliJ IDEA
1. Abrir la carpeta `3.E1.08` como proyecto.
2. Marcar `src` como **Sources Root** si IntelliJ no reconoce las clases.
3. Abrir `src/Main.java`.
4. Ejecutar el método `main` con **Run**.

## 10. Captura de ejecución
A continuación, se muestra la captura del resultado del ejercicio ejecutado en consola.

![Captura de ejecución de 3.E1.08](Compilado.3.E1.08.png)
