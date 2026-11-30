public abstract class CreadorDocumento {


    public abstract Documento crearDocumento();


    public void nuevoDocumento() {
        Documento documento = crearDocumento();
        documento.abrir();
    }
}
