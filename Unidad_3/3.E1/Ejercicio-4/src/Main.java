public class Main {
    public static void main(String[] args) {
        // Reporte con datos correctos
        Reporte reporte = new Reporte("Informe mensual - Octubre", new String[]{"Concepto", "Monto"});
        reporte.agregarFila("Ventas", "150000.50");
        reporte.agregarFila("Compras", "90000");
        reporte.agregarFila("Impuestos", "25000.75");

        System.out.println("=== Exportando a PDF ===");
        CreadorExportador creadorPDF = new CreadorPDF();
        creadorPDF.generarReporte(reporte);

        System.out.println("=== Exportando a CSV ===");
        CreadorExportador creadorCSV = new CreadorCSV();
        creadorCSV.generarReporte(reporte);

        // Reporte con un monto inválido para probar la validación
        Reporte reporteInvalido = new Reporte("Informe con error", new String[]{"Concepto", "Monto"});
        reporteInvalido.agregarFila("Alquiler", "abc");

        System.out.println("=== Reporte con datos inválidos ===");
        creadorCSV.generarReporte(reporteInvalido);
    }
}
