// Encapsula todo lo relacionado con el formato PDF.
// En un caso real acá se usaría una librería de PDF; se simula con println.
public class ExportadorPDF implements Exportador {

    @Override
    public boolean validar(Reporte reporte) {
        // Regla propia del PDF: el título es obligatorio
        if (reporte.getTitulo() == null || reporte.getTitulo().isBlank()) {
            System.out.println("[PDF] Validación fallida: el reporte necesita un título");
            return false;
        }

        for (String[] fila : reporte.getFilas()) {
            if (fila.length != reporte.getEncabezados().length) {
                System.out.println("[PDF] Validación fallida: una fila no tiene la misma cantidad de columnas que los encabezados");
                return false;
            }
            String monto = fila[fila.length - 1];
            if (!esNumero(monto)) {
                System.out.println("[PDF] Validación fallida: el monto '" + monto + "' no es un número");
                return false;
            }
        }
        return true;
    }

    @Override
    public void exportar(Reporte reporte) {
        System.out.println("[PDF] ===== " + reporte.getTitulo() + " =====");
        System.out.println("[PDF] " + String.join(" | ", reporte.getEncabezados()));
        for (String[] fila : reporte.getFilas()) {
            System.out.println("[PDF] " + String.join(" | ", fila));
        }
    }

    private boolean esNumero(String texto) {
        try {
            Double.parseDouble(texto);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
