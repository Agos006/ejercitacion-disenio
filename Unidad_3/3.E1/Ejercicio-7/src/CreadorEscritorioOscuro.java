public class CreadorEscritorioOscuro extends CreadorComponentes {

    @Override
    public Boton crearBoton(String etiqueta) {
        return new BotonEscritorioOscuro(etiqueta);
    }

    @Override
    public CampoTexto crearCampoTexto(String sugerencia) {
        return new CampoTextoEscritorioOscuro(sugerencia);
    }
}
