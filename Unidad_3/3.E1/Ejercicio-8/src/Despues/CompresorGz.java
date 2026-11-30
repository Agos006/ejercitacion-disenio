package Despues;

public class CompresorGz implements Compresor {

    @Override
    public void comprimir(String archivo) {
        System.out.println("Comprimiendo '" + archivo + "' en formato GZ");
    }
}
