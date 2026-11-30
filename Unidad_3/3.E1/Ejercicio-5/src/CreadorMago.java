public class CreadorMago extends CreadorPersonaje {

    @Override
    public Personaje crearPersonaje(String nombre) {
        Personaje personaje = new Mago(nombre);
        personaje.setArma(new Arma("Bastón arcano", 25));
        return personaje;
    }
}