public class DocumentoTextoPlano implements Documento {

    @Override
    public void abrir() {
        System.out.println("Abriendo documento de texto plano (.txt)");
    }
}