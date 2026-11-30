public class CreadorMonedero extends CreadorPasarela {

    @Override
    public PasarelaPago crearPasarela() {
        return new PasarelaMonedero();
    }
}
