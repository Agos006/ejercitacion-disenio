package Despues;

public class CreadorTar extends CreadorCompresor {

    @Override
    public Compresor crearCompresor() {
        return new CompresorTar();
    }
}
