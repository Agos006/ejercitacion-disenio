// Esta clase concentra la decisión de qué creador usar.
// Está separada de la lógica de negocio a propósito.
public class SelectorCreador {

    public static CreadorConexion obtenerCreador(String motor) {
        if (motor.equalsIgnoreCase("sqlite")) {
            return new CreadorSQLite();
        } else if (motor.equalsIgnoreCase("postgresql")) {
            return new CreadorPostgreSQL();
        } else {
            throw new IllegalArgumentException("Motor no soportado: " + motor);
        }
    }
}
