public class Main {
    interface DocumentoFiscal { void emitir(); }
    static class FacturaFiscal implements DocumentoFiscal {
        public void emitir() { System.out.println("Factura fiscal simulada: jurisdicción AR, CAE de prueba y sello DEMO"); }
    }
    static class TicketFiscal implements DocumentoFiscal {
        public void emitir() { System.out.println("Ticket fiscal simulado: jurisdicción AR, código de autorización DEMO"); }
    }
    abstract static class Creador {
        protected abstract DocumentoFiscal crear();
        public void ejecutar() { DocumentoFiscal producto = crear(); producto.emitir(); }
    }
    static class CreadorFactura extends Creador { protected DocumentoFiscal crear() { return new FacturaFiscal(); } }
    static class CreadorTicket extends Creador { protected DocumentoFiscal crear() { return new TicketFiscal(); } }
    public static void main(String[] args) {
        System.out.println("=== Sistema Empresarial de Emisión de Comprobantes Fiscales ===");
        new CreadorFactura().ejecutar();
        new CreadorTicket().ejecutar();
    }
}
