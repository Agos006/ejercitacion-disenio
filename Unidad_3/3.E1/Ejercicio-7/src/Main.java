public class Main {
    public static void main(String[] args) {
        System.out.println("=== Tema escritorio oscuro ===");
        Formulario formularioEscritorio = new Formulario(new CreadorEscritorioOscuro());
        formularioEscritorio.mostrar();
        formularioEscritorio.simularUso("carlos");

        System.out.println();

        System.out.println("=== Tema móvil minimalista ===");
        Formulario formularioMovil = new Formulario(new CreadorMovilMinimalista());
        formularioMovil.mostrar();
        formularioMovil.simularUso("carlos");
    }
}