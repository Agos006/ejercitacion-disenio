public abstract class CreadorConexion {

    // Factory Method: cada subclase decide qué conexión crear
    public abstract Conexion crearConexion();
}