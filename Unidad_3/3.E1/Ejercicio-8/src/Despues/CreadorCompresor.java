package Despues;

public abstract class CreadorCompresor {

    // Factory Method: cada subclase decide qué compresor crear
    public abstract Compresor crearCompresor();
}
