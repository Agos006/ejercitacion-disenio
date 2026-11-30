// Elige el creador según el medio de pago indicado en la orden.
// Está separado de la lógica de negocio.
public class SelectorCreador {

    public static CreadorPasarela obtenerCreador(Orden orden) {
        String medio = orden.getMedioPago();

        if (medio.equalsIgnoreCase("tarjeta")) {
            return new CreadorTarjeta();
        } else if (medio.equalsIgnoreCase("transferencia")) {
            return new CreadorTransferencia();
        } else if (medio.equalsIgnoreCase("monedero")) {
            return new CreadorMonedero();
        } else {
            throw new IllegalArgumentException("Medio de pago no soportado: " + medio);
        }
    }
}
