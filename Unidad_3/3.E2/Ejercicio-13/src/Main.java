public class Main {
    interface Alerta { void enviar(String mensaje); }
    static class AlertaConsola implements Alerta {
        public void enviar(String mensaje) { System.out.println("[CONSOLA] CPU al 90%"); }
    }
    static class AlertaArchivo implements Alerta {
        public void enviar(String mensaje) { System.out.println("[LOG SIMULADO] CPU al 90%"); }
    }
    abstract static class Creador {
        protected abstract Alerta crear();
        public void ejecutar() { Alerta producto = crear(); producto.enviar("CPU al 90%"); }
    }
    static class CreadorConsola extends Creador { protected Alerta crear() { return new AlertaConsola(); } }
    static class CreadorArchivo extends Creador { protected Alerta crear() { return new AlertaArchivo(); } }
    public static void main(String[] args) {
        System.out.println("=== Sistema de Alertas por Canal de Texto ===");
        new CreadorConsola().ejecutar();
        new CreadorArchivo().ejecutar();
    }
}
