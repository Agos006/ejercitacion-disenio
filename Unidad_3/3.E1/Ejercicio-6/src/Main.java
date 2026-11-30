public class Main {
    public static void main(String[] args) {
        ServicioPagos servicio = new ServicioPagos();

        Orden[] ordenes = {
                new Orden("Ana", 20000, "tarjeta"),
                new Orden("Luis", 50000, "transferencia"),
                new Orden("Sofía", 5000, "monedero"),
                new Orden("Pedro", 50, "tarjeta")   // no alcanza el mínimo
        };

        for (Orden orden : ordenes) {
            System.out.println("Orden de " + orden.getCliente() + " - medio: " + orden.getMedioPago());
            try {
                Comprobante comprobante = servicio.procesarOrden(orden);
                comprobante.mostrar();
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}