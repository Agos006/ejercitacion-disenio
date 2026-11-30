package Despues;

// Lógica de negocio: recibe el creador desde afuera (inversión de control)
// y solo trabaja con las abstracciones CreadorCompresor y Compresor.
public class ServicioCompresion {

    private CreadorCompresor creador;

    public ServicioCompresion(CreadorCompresor creador) {
        this.creador = creador;
    }

    public void comprimirArchivo(String archivo) {
        Compresor compresor = creador.crearCompresor();
        compresor.comprimir(archivo);
    }
}
