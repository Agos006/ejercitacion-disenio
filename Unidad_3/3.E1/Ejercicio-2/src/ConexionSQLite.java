public class ConexionSQLite implements Conexion {

    private String rutaArchivo;

    public ConexionSQLite(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    @Override
    public void conectar() {
        System.out.println("Conectando a SQLite usando el archivo: " + rutaArchivo);
    }

    @Override
    public void ejecutarConsultaDePrueba() {
        System.out.println("[SQLite] Ejecutando: SELECT 1");
    }

    @Override
    public void cerrar() {
        System.out.println("Cerrando conexión con SQLite");
    }
}
