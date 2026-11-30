public class BotonMovilMinimalista implements Boton {

    private String etiqueta;

    public BotonMovilMinimalista(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    @Override
    public void renderizar() {
        System.out.println("[Móvil Minimalista] Botón ( " + etiqueta + " ) - fondo blanco, esquinas redondeadas, sin bordes");
    }

    @Override
    public void pulsar() {
        System.out.println("[Móvil Minimalista] Botón '" + etiqueta + "' tocado: efecto de onda suave");
    }
}