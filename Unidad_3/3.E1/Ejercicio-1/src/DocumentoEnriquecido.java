public class DocumentoEnriquecido implements Documento {

    @Override
    public void abrir() {
        System.out.println("Abriendo documento enriquecido (.rtf) con formato y estilos");
    }
}