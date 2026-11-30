package Despues;

public class CreadorZip extends CreadorCompresor {

    @Override
    public Compresor crearCompresor() {
        return new CompresorZip();
    }
}