public class Main {
    public static void main(String[] args) {
        // El cliente solo indica el tipo eligiendo el creador.
        // No hay ifs ni "new" de personajes acá.
        CreadorPersonaje creador;

        creador = new CreadorGuerrero();
        Personaje guerrero = creador.crearPersonaje("Thorin");
        guerrero.mostrarFicha();

        creador = new CreadorMago();
        Personaje mago = creador.crearPersonaje("Merlina");
        mago.mostrarFicha();

        creador = new CreadorArquero();
        Personaje arquero = creador.crearPersonaje("Legolas");
        arquero.mostrarFicha();
    }
}