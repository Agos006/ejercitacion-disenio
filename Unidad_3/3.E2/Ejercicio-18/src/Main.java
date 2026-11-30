public class Main {
    interface Importador { void importar(); }
    static class ImportadorCSV implements Importador {
        public void importar() { System.out.println("Importando registros desde archivo.csv mediante lector CSV"); }
    }
    static class ImportadorJSON implements Importador {
        public void importar() { System.out.println("Importando registros desde archivo.json mediante lector JSON"); }
    }
    abstract static class Creador {
        protected abstract Importador crear();
        public void ejecutar() { Importador producto = crear(); producto.importar(); }
    }
    static class CreadorCSV extends Creador { protected Importador crear() { return new ImportadorCSV(); } }
    static class CreadorJSON extends Creador { protected Importador crear() { return new ImportadorJSON(); } }
    public static void main(String[] args) {
        System.out.println("=== Refactorización de Código Condicional hacia Factory Method ===");
        new CreadorCSV().ejecutar();
        new CreadorJSON().ejecutar();
    }
}
