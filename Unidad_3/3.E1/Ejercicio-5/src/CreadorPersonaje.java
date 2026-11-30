public abstract class CreadorPersonaje {

    // Factory Method: cada subclase decide qué personaje crear
    // y le asigna su arma inicial
    public abstract Personaje crearPersonaje(String nombre);
}