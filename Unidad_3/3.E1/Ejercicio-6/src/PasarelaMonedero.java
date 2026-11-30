public class PasarelaMonedero implements PasarelaPago {

    @Override
    public double getMontoMinimo() {
        return 10;
    }

    @Override
    public String getNombre() {
        return "Monedero digital";
    }

    @Override
    public Comprobante cobrar(double monto) {
        // Regla propia: comisión del 2%
        double comision = monto * 2 / 100;
        return new Comprobante(getNombre(), monto, comision);
    }
}
