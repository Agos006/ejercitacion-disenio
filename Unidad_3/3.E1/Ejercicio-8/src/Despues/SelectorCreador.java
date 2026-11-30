package Despues;

// Única responsabilidad: elegir el creador según el formato.
// Es el único lugar del sistema donde aparece esta decisión.
public class SelectorCreador {

    public static CreadorCompresor obtenerCreador(String formato) {
        if (formato.equalsIgnoreCase("zip")) {
            return new CreadorZip();
        } else if (formato.equalsIgnoreCase("tar")) {
            return new CreadorTar();
        } else if (formato.equalsIgnoreCase("gz")) {
            return new CreadorGz();
        } else {
            throw new IllegalArgumentException("Formato no soportado: " + formato);
        }
    }
}
