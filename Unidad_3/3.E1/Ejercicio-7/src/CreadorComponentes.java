public abstract class CreadorComponentes {

    // Factory Methods: cada subclase decide qué componentes crear
    // y todos comparten el mismo estilo visual
    public abstract Boton crearBoton(String etiqueta);

    public abstract CampoTexto crearCampoTexto(String sugerencia);
}