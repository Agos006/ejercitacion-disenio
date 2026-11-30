public interface PasarelaPago {
    double getMontoMinimo();
    String getNombre();
    Comprobante cobrar(double monto);
}
