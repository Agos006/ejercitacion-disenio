public class Main {
    public static void main(String[] args) {
        // El cliente solo usa las abstracciones, nunca hace "new" de un documento
        CreadorDocumento creador;

        creador = new CreadorTextoPlano();
        Documento doc1 = creador.crearDocumento();
        doc1.abrir();

        creador = new CreadorEnriquecido();
        Documento doc2 = creador.crearDocumento();
        doc2.abrir();
    }
}