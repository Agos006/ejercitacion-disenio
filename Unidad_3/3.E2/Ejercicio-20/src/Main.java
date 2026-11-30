public class Main {
    interface Titulo { void emitir(); }
    static class TituloProvincial implements Titulo {
        public void emitir() { System.out.println("Título provincial simulado | validación notarial DEMO | firma no certificada"); }
    }
    static class TituloNacional implements Titulo {
        public void emitir() { System.out.println("Título nacional simulado | validación notarial DEMO | firma no certificada"); }
    }
    abstract static class Creador {
        protected abstract Titulo crear();
        public void ejecutar() { Titulo producto = crear(); producto.emitir(); }
    }
    static class CreadorProvincial extends Creador { protected Titulo crear() { return new TituloProvincial(); } }
    static class CreadorNacional extends Creador { protected Titulo crear() { return new TituloNacional(); } }
    public static void main(String[] args) {
        System.out.println("=== Sistema Empresarial de Emisión de Títulos de Propiedad ===");
        new CreadorProvincial().ejecutar();
        new CreadorNacional().ejecutar();
    }
}
