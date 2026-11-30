public class CampoTextoEscritorioOscuro implements CampoTexto {

    private String sugerencia;
    private String contenido = "";

    public CampoTextoEscritorioOscuro(String sugerencia) {
        this.sugerencia = sugerencia;
    }

    @Override
    public void renderizar() {
        System.out.println("[Escritorio Oscuro] Campo de texto | " + sugerencia + " | - fondo negro, texto blanco, borde gris");
    }

    @Override
    public void escribir(String texto) {
        contenido = texto;
        System.out.println("[Escritorio Oscuro] Texto ingresado: " + contenido + " (cursor parpadeante)");
    }
}
