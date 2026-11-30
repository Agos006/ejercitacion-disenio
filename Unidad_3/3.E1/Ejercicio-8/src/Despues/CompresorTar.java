package Despues;

public class CompresorTar implements Compresor {

    @Override
    public void comprimir(String archivo) {
        System.out.println("Comprimiendo '" + archivo + "' en formato TAR");
    }
}
