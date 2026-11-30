# 3.E1.10 – Sistema Empresarial de Emisión de Comprobantes Fiscales

## 1. Objetivo del ejercicio
Aplicar el patrón **Factory Method** para delegar la creación de productos en creadores concretos y evitar que el cliente instancie directamente las implementaciones.

## 2. Planteamiento del problema
El sistema necesita trabajar con más de una variante de documentofiscal. La lógica principal debe depender de una abstracción y no de clases concretas.

## 3. Solución propuesta
Se define la interfaz `DocumentoFiscal`, dos productos concretos (`FacturaFiscal` y `TicketFiscal`) y una clase creadora abstracta con el método de fábrica `crear()`. Los creadores concretos deciden qué producto instanciar.

## 4. Estructura del ejercicio
- `Main.java`: contiene la interfaz del producto, las implementaciones concretas, el creador abstracto, los creadores concretos y el cliente de prueba. Se mantiene en un único archivo para facilitar la compilación independiente.

## 5. Funcionamiento del programa
El método `main` ejecuta ambos creadores. Cada uno instancia su producto mediante el método de fábrica y ejecuta la operación correspondiente.

## 6. Resultado esperado
```text
=== Sistema Empresarial de Emisión de Comprobantes Fiscales ===
Factura fiscal simulada: jurisdicción AR, CAE de prueba y sello DEMO
Ticket fiscal simulado: jurisdicción AR, código de autorización DEMO
```

## 7. Conceptos aplicados
- Factory Method.
- Abstracción e interfaces.
- Herencia y polimorfismo.
- Desacoplamiento entre cliente y productos concretos.

## 8. Consideraciones
Las operaciones externas se representan mediante mensajes de consola. En particular, las conexiones IoT, almacenamiento cloud, dispositivos, documentos fiscales y títulos legales son **simulaciones académicas**: no realizan conexiones reales, no generan documentos oficiales ni producen firmas digitales certificadas.

## 9. Cómo ejecutar en IntelliJ IDEA
1. Abrir esta carpeta como proyecto.
2. Abrir `src/Main.java`.
3. Seleccionar el método `main` y presionar **Run** (ícono verde).
4. Verificar los mensajes en la consola.

## 10. Captura de ejecución
A continuación, se muestra la captura del resultado del ejercicio ejecutado en consola.

![Captura de ejecución de 3.E1.10](Compilado.3.E1.10.png)
