public class Main {
    interface Enemigo { void mostrar(); }
    static class Soldado implements Enemigo {
        public void mostrar() { System.out.println("Soldado | vida: 100 | ataque: 15 | velocidad: 5 | táctica: patrullar"); }
    }
    static class DronCombate implements Enemigo {
        public void mostrar() { System.out.println("Dron de combate | vida: 70 | ataque: 25 | velocidad: 12 | táctica: vigilancia aérea"); }
    }
    abstract static class Creador {
        protected abstract Enemigo crear();
        public void ejecutar() { Enemigo producto = crear(); producto.mostrar(); }
    }
    static class CreadorSoldado extends Creador { protected Enemigo crear() { return new Soldado(); } }
    static class CreadorDron extends Creador { protected Enemigo crear() { return new DronCombate(); } }
    public static void main(String[] args) {
        System.out.println("=== Generador de Enemigos para Videojuego de Acción ===");
        new CreadorSoldado().ejecutar();
        new CreadorDron().ejecutar();
    }
}
