public class Main {
    interface Sensor { void leer(); }
    static class SensorI2C implements Sensor {
        public void leer() { System.out.println("Sensor I2C inicializado en dirección 0x48 | temperatura: 23.5 °C"); }
    }
    static class SensorModBus implements Sensor {
        public void leer() { System.out.println("Sensor ModBus inicializado en dirección 1 | temperatura: 23.7 °C"); }
    }
    abstract static class Creador {
        protected abstract Sensor crear();
        public void ejecutar() { Sensor producto = crear(); producto.leer(); }
    }
    static class CreadorI2C extends Creador { protected Sensor crear() { return new SensorI2C(); } }
    static class CreadorModBus extends Creador { protected Sensor crear() { return new SensorModBus(); } }
    public static void main(String[] args) {
        System.out.println("=== Fábrica Avanzada de Sensores Ambientales para IoT ===");
        new CreadorI2C().ejecutar();
        new CreadorModBus().ejecutar();
    }
}
