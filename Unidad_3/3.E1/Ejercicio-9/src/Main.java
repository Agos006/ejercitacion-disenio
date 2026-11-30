public class Main {
    interface Conector { void conectar(); }
    static class ConectorMqtt implements Conector {
        public void conectar() { System.out.println("Conectando por MQTT con TLS y registrando métricas iniciales"); }
    }
    static class ConectorHttp implements Conector {
        public void conectar() { System.out.println("Conectando por HTTP seguro y registrando métricas iniciales"); }
    }
    abstract static class Creador {
        protected abstract Conector crear();
        public void ejecutar() { Conector producto = crear(); producto.conectar(); }
    }
    static class CreadorMqtt extends Creador { protected Conector crear() { return new ConectorMqtt(); } }
    static class CreadorHTTP extends Creador { protected Conector crear() { return new ConectorHttp(); } }
    public static void main(String[] args) {
        System.out.println("=== Fábrica Avanzada de Conectores IoT para Telemetría ===");
        new CreadorMqtt().ejecutar();
        new CreadorHTTP().ejecutar();
    }
}
