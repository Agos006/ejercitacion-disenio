public class Main {
    interface Componente { void renderizar(); }
    static class BotonMinimalista implements Componente {
        public void renderizar() { System.out.println("Botón minimalista [Aceptar] | plataforma: escritorio"); }
    }
    static class EtiquetaMinimalista implements Componente {
        public void renderizar() { System.out.println("Etiqueta minimalista [Usuario] | plataforma: móvil"); }
    }
    abstract static class Creador {
        protected abstract Componente crear();
        public void ejecutar() { Componente producto = crear(); producto.renderizar(); }
    }
    static class CreadorBoton extends Creador { protected Componente crear() { return new BotonMinimalista(); } }
    static class CreadorEtiqueta extends Creador { protected Componente crear() { return new EtiquetaMinimalista(); } }
    public static void main(String[] args) {
        System.out.println("=== Generador de Componentes de Interfaz Gráfica Minimalista ===");
        new CreadorBoton().ejecutar();
        new CreadorEtiqueta().ejecutar();
    }
}
