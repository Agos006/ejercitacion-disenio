public class CreadorPDF extends CreadorExportador {

    @Override
    public Exportador crearExportador() {
        return new ExportadorPDF();
    }
}
