public class CreadorTarjeta extends CreadorPasarela {

    @Override
    public PasarelaPago crearPasarela() {
        return new PasarelaTarjeta();
    }
}