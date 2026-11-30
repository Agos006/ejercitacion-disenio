public interface Exportador {
    boolean validar(Reporte reporte);
    void exportar(Reporte reporte);
}