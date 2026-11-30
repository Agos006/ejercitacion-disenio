public class CreadorCSV extends CreadorExportador {

    @Override
    public Exportador crearExportador() {
        return new ExportadorCSV();
    }
}