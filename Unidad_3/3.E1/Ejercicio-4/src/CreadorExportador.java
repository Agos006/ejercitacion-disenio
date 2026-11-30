public abstract class CreadorExportador {

    // Factory Method: cada subclase decide qué exportador crear
    public abstract Exportador crearExportador();

    // Método plantilla: combina la validación con la creación del exportador
    public void generarReporte(Reporte reporte) {
        // 1. Validación general (igual para todos los formatos)
        if (!validacionBasica(reporte)) {
            System.out.println("No se exportó el reporte: faltan datos básicos");
            return;
        }

        // 2. Creación del exportador mediante el factory method
        Exportador exportador = crearExportador();

        // 3. Validación propia del formato y exportación
        if (exportador.validar(reporte)) {
            exportador.exportar(reporte);
        } else {
            System.out.println("No se exportó el reporte: los datos no son válidos");
        }
    }

    private boolean validacionBasica(Reporte reporte) {
        return reporte != null
                && reporte.getEncabezados() != null
                && reporte.getEncabezados().length > 0
                && !reporte.getFilas().isEmpty();
    }
}