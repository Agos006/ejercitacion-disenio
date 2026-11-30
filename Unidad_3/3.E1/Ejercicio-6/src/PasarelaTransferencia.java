public class PasarelaTransferencia implements PasarelaPago {

    @Override
    public double getMontoMinimo() {
        return 1000;
    }

    @Override
    public String getNombre() {
        return "Transferencia bancaria";
    }

    @Override
    public Comprobante cobrar(double monto) {
        // Regla propia: comisión fija de 150
        double comision = 150;
        return new Comprobante(getNombre(), monto, comision);
    }
}
