public class CampoTextoMovilMinimalista implements CampoTexto {

    private String sugerencia;
    private String contenido = "";

    public CampoTextoMovilMinimalista(String sugerencia) {
        this.sugerencia = sugerencia;
    }

    @Override
    public void renderizar() {
        System.out.println("[Móvil Minimalista] Campo de texto " + sugerencia + " ____ - fondo blanco, solo línea inferior");
    }

    @Override
    public void escribir(String texto) {
        contenido = texto;
        System.out.println("[Móvil Minimalista] Texto ingresado: " + contenido + " (teclado en pantalla abierto)");
    }
}
