public class Main {
    public static void main(String[] args) {
        // Alerta por correo
        ServicioAlertas servicioCorreo = new ServicioAlertas(new CreadorEmail());
        servicioCorreo.enviarAlerta("Tu factura ya está disponible");

        // Alerta por SMS
        ServicioAlertas servicioSms = new ServicioAlertas(new CreadorSMS());
        servicioSms.enviarAlerta("Tu código de verificación es 4821");
    }
}