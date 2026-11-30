public class Main {
    interface Repositorio { void guardar(String archivo); }
    static class RepositorioLocal implements Repositorio {
        public void guardar(String archivo) { System.out.println("Guardando informe.txt en carpeta local simulada"); }
    }
    static class RepositorioNube implements Repositorio {
        public void guardar(String archivo) { System.out.println("Guardando informe.txt en almacenamiento cloud simulado"); }
    }
    abstract static class Creador {
        protected abstract Repositorio crear();
        public void ejecutar() { Repositorio producto = crear(); producto.guardar("informe.txt"); }
    }
    static class CreadorLocal extends Creador { protected Repositorio crear() { return new RepositorioLocal(); } }
    static class CreadorNube extends Creador { protected Repositorio crear() { return new RepositorioNube(); } }
    public static void main(String[] args) {
        System.out.println("=== Creador de Conexiones a Repositorios de Archivos ===");
        new CreadorLocal().ejecutar();
        new CreadorNube().ejecutar();
    }
}
