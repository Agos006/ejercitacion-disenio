package Antes;

// PROBLEMA: la lógica de negocio decide e instancia los compresores.
// Si se agrega un formato nuevo, hay que modificar esta clase
// (y todas las demás que tengan un bloque como este).
public class ServicioCompresionHeredado {

    public void comprimirArchivo(String archivo, String formato) {
        Compresor compresor;

        if (formato.equalsIgnoreCase("zip")) {
            compresor = new CompresorZip();
        } else if (formato.equalsIgnoreCase("tar")) {
            compresor = new CompresorTar();
        } else if (formato.equalsIgnoreCase("gz")) {
            compresor = new CompresorGz();
        } else {
            throw new IllegalArgumentException("Formato no soportado: " + formato);
        }

        compresor.comprimir(archivo);
    }
}
