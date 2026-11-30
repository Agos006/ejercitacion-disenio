// Pantalla de login. Pide todos sus componentes al mismo creador,
// así es imposible mezclar estilos. Solo conoce las interfaces.
public class Formulario {

    private CampoTexto campoUsuario;
    private Boton botonIngresar;

    public Formulario(CreadorComponentes creador) {
        this.campoUsuario = creador.crearCampoTexto("Usuario");
        this.botonIngresar = creador.crearBoton("Ingresar");
    }

    public void mostrar() {
        campoUsuario.renderizar();
        botonIngresar.renderizar();
    }

    public void simularUso(String usuario) {
        campoUsuario.escribir(usuario);
        botonIngresar.pulsar();
    }
}