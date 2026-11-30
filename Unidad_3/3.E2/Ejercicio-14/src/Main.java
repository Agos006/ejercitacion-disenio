public class Main {
    interface Comprobante { void emitir(); }
    static class FacturaPDF implements Comprobante {
        public void emitir() { System.out.println("Factura PDF simulada | subtotal: 1000.00 | IVA: 210.00 | total: 1210.00"); }
    }
    static class TicketSimple implements Comprobante {
        public void emitir() { System.out.println("Ticket simplificado simulado | total: 1210.00"); }
    }
    abstract static class Creador {
        protected abstract Comprobante crear();
        public void ejecutar() { Comprobante producto = crear(); producto.emitir(); }
    }
    static class CreadorPDF extends Creador { protected Comprobante crear() { return new FacturaPDF(); } }
    static class CreadorTicket extends Creador { protected Comprobante crear() { return new TicketSimple(); } }
    public static void main(String[] args) {
        System.out.println("=== Fábrica de Generadores de Facturas Comerciales ===");
        new CreadorPDF().ejecutar();
        new CreadorTicket().ejecutar();
    }
}
