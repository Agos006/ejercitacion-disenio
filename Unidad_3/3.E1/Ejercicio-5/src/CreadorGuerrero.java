public class CreadorGuerrero extends CreadorPersonaje {

    @Override
    public Personaje crearPersonaje(String nombre) {
        Personaje personaje = new Guerrero(nombre);
        personaje.setArma(new Arma("Espada de hierro", 18));
        return personaje;
    }
}