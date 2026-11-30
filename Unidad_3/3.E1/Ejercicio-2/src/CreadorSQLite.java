public class CreadorSQLite extends CreadorConexion {

    @Override
    public Conexion crearConexion() {
        // Conector ya configurado con sus parámetros
        return new ConexionSQLite("datos.db");
    }
}