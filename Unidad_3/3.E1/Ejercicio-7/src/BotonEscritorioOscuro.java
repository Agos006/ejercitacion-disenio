public class BotonEscritorioOscuro implements Boton {

    private String etiqueta;

    public BotonEscritorioOscuro(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    @Override
    public void renderizar() {
        System.out.println("[Escritorio Oscuro] Botón [ " + etiqueta + " ] - fondo gris oscuro, texto claro, bordes rectos");
    }

    @Override
    public void pulsar() {
        System.out.println("[Escritorio Oscuro] Botón '" + etiqueta + "' pulsado: se resalta en azul");
    }
}