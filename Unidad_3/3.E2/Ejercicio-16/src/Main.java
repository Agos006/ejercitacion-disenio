public class Main {
    interface Envio { void cotizar(double peso); }
    static class EnvioPostal implements Envio {
        public void cotizar(double peso) { System.out.println("Postal | entrega estimada: 5 días | costo: 2500.00"); }
    }
    static class EnvioExpress implements Envio {
        public void cotizar(double peso) { System.out.println("Express | entrega estimada: 1 día | costo: 5200.00"); }
    }
    abstract static class Creador {
        protected abstract Envio crear();
        public void ejecutar() { Envio producto = crear(); producto.cotizar(2.0); }
    }
    static class CreadorPostal extends Creador { protected Envio crear() { return new EnvioPostal(); } }
    static class CreadorExpress extends Creador { protected Envio crear() { return new EnvioExpress(); } }
    public static void main(String[] args) {
        System.out.println("=== Factoría de Métodos de Envío Logístico ===");
        new CreadorPostal().ejecutar();
        new CreadorExpress().ejecutar();
    }
}
