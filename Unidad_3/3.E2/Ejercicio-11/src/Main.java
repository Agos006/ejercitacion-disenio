public class Main {
    interface Perfil { void mostrar(); }
    static class PerfilEstudiante implements Perfil {
        public void mostrar() { System.out.println("Perfil ESTUDIANTE | permisos: consultar_material, entregar_trabajos"); }
    }
    static class PerfilDocente implements Perfil {
        public void mostrar() { System.out.println("Perfil DOCENTE | permisos: publicar_material, corregir_trabajos"); }
    }
    abstract static class Creador {
        protected abstract Perfil crear();
        public void ejecutar() { Perfil producto = crear(); producto.mostrar(); }
    }
    static class CreadorEstudiante extends Creador { protected Perfil crear() { return new PerfilEstudiante(); } }
    static class CreadorDocente extends Creador { protected Perfil crear() { return new PerfilDocente(); } }
    public static void main(String[] args) {
        System.out.println("=== Generador Básico de Perfiles de Usuario ===");
        new CreadorEstudiante().ejecutar();
        new CreadorDocente().ejecutar();
    }
}
