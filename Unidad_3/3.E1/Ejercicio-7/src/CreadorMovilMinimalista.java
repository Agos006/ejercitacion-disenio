public class CreadorMovilMinimalista extends CreadorComponentes {

    @Override
    public Boton crearBoton(String etiqueta) {
        return new BotonMovilMinimalista(etiqueta);
    }

    @Override
    public CampoTexto crearCampoTexto(String sugerencia) {
        return new CampoTextoMovilMinimalista(sugerencia);
    }
}
