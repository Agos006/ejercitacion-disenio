// Lógica de negocio: solo conoce CreadorConexion y Conexion.
// No sabe si abajo hay SQLite o PostgreSQL.
public class ServicioConsultas {

    private CreadorConexion creador;

    public ServicioConsultas(CreadorConexion creador) {
        this.creador = creador;
    }

    public void probarConexion() {
        Conexion conexion = creador.crearConexion();
        conexion.conectar();
        conexion.ejecutarConsultaDePrueba();
        conexion.cerrar();
    }
}