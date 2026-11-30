public class CreadorPostgreSQL extends CreadorConexion {

    @Override
    public Conexion crearConexion() {
        // Conector ya configurado con sus parámetros
        return new ConexionPostgreSQL("localhost", 5432, "mi_base");
    }
}