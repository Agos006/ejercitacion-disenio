package Despues;

public class CreadorGz extends CreadorCompresor {

    @Override
    public Compresor crearCompresor() {
        return new CompresorGz();
    }
}