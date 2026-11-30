public class PasarelaTarjeta implements PasarelaPago {

    @Override
    public double getMontoMinimo() {
        return 100;
    }

    @Override
    public String getNombre() {
        return "Tarjeta de crédito";
    }

    @Override
    public Comprobante cobrar(double monto) {
        // Regla propia: recargo del 5%
        double comision = monto * 5 / 100;
        return new Comprobante(getNombre(), monto, comision);
    }
}