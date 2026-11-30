// Encapsula todo lo relacionado con el formato CSV.
public class ExportadorCSV implements Exportador {

    @Override
    public boolean validar(Reporte reporte) {
        for (String[] fila : reporte.getFilas()) {
            if (fila.length != reporte.getEncabezados().length) {
                System.out.println("[CSV] Validación fallida: una fila no tiene la misma cantidad de columnas que los encabezados");
                return false;
            }
            // Regla propia del CSV: las comas romperían las columnas
            for (String campo : fila) {
                if (campo.contains(",")) {
                    System.out.println("[CSV] Validación fallida: el campo '" + campo + "' contiene una coma");
                    return false;
                }
            }
            String monto = fila[fila.length - 1];
            if (!esNumero(monto)) {
                System.out.println("[CSV] Validación fallida: el monto '" + monto + "' no es un número");
                return false;
            }
        }
        return true;
    }

    @Override
    public void exportar(Reporte reporte) {
        System.out.println("[CSV] " + String.join(",", reporte.getEncabezados()));
        for (String[] fila : reporte.getFilas()) {
            System.out.println("[CSV] " + String.join(",", fila));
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