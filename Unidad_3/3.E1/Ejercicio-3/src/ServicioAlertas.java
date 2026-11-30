// Clase consumidora: solo conoce la interfaz Notificacion
// y el creador abstracto. No sabe si es email o SMS.
public class ServicioAlertas {

    private CreadorNotificacion creador;

    public ServicioAlertas(CreadorNotificacion creador) {
        this.creador = creador;
    }

    public void enviarAlerta(String mensaje) {
        Notificacion notificacion = creador.crearNotificacion();
        notificacion.enviar(mensaje);
    }
}