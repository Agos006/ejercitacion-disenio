public abstract class CreadorPasarela {

    // Factory Method: cada subclase decide qué pasarela crear
    public abstract PasarelaPago crearPasarela();

    // Usa el factory method y valida el monto mínimo de la pasarela creada
    public PasarelaPago obtenerPasarela(double monto) {
        PasarelaPago pasarela = crearPasarela();

        if (monto < pasarela.getMontoMinimo()) {
            throw new IllegalArgumentException("El monto " + monto + " no alcanza el mínimo de "
                    + pasarela.getNombre() + " (" + pasarela.getMontoMinimo() + ")");
        }

        return pasarela;
    }
}
