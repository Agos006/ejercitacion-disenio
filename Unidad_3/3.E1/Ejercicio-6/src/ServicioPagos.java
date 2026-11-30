// Lógica de negocio: no conoce ninguna pasarela concreta.
public class ServicioPagos {

    public Comprobante procesarOrden(Orden orden) {
        CreadorPasarela creador = SelectorCreador.obtenerCreador(orden);
        PasarelaPago pasarela = creador.obtenerPasarela(orden.getMonto());
        return pasarela.cobrar(orden.getMonto());
    }
}