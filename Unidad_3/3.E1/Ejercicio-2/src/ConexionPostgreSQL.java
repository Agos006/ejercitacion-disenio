public class ConexionPostgreSQL implements Conexion {

    private String host;
    private int puerto;
    private String baseDeDatos;

    public ConexionPostgreSQL(String host, int puerto, String baseDeDatos) {
        this.host = host;
        this.puerto = puerto;
        this.baseDeDatos = baseDeDatos;
    }

    @Override
    public void conectar() {
        System.out.println("Conectando a PostgreSQL en " + host + ":" + puerto + "/" + baseDeDatos);
    }

    @Override
    public void ejecutarConsultaDePrueba() {
        System.out.println("[PostgreSQL] Ejecutando: SELECT version()");
    }

    @Override
    public void cerrar() {
        System.out.println("Cerrando conexión con PostgreSQL");
    }
}
