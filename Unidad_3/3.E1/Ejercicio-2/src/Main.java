public class Main {
    public static void main(String[] args) {
        // Simula el parámetro que configuró el usuario
        String motorConfigurado = "sqlite";

        CreadorConexion creador = SelectorCreador.obtenerCreador(motorConfigurado);
        ServicioConsultas servicio = new ServicioConsultas(creador);
        servicio.probarConexion();

        System.out.println("-----");

        // Cambiando solo el parámetro, se usa otro motor
        motorConfigurado = "postgresql";

        creador = SelectorCreador.obtenerCreador(motorConfigurado);
        servicio = new ServicioConsultas(creador);
        servicio.probarConexion();
    }
}
