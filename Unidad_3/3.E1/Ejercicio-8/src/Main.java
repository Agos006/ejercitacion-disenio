import Despues.CreadorCompresor;
import Despues.SelectorCreador;
import Despues.ServicioCompresion;

public class Main{

    public static void main(String[] args) {

        String archivo = "documento.txt";

        System.out.println("=== Compresión ZIP ===");
        CreadorCompresor creadorZip =
                SelectorCreador.obtenerCreador("zip");
        ServicioCompresion servicioZip =
                new ServicioCompresion(creadorZip);
        servicioZip.comprimirArchivo(archivo);

        System.out.println();

        System.out.println("=== Compresión TAR ===");
        CreadorCompresor creadorTar =
                SelectorCreador.obtenerCreador("tar");
        ServicioCompresion servicioTar =
                new ServicioCompresion(creadorTar);
        servicioTar.comprimirArchivo(archivo);

        System.out.println();

        System.out.println("=== Compresión GZ ===");
        CreadorCompresor creadorGz =
                SelectorCreador.obtenerCreador("gz");
        ServicioCompresion servicioGz =
                new ServicioCompresion(creadorGz);
        servicioGz.comprimirArchivo(archivo);
    }
}