public abstract class CreadorNotificacion {

    // Factory Method: cada subclase decide qué notificación crear
    public abstract Notificacion crearNotificacion();
}
