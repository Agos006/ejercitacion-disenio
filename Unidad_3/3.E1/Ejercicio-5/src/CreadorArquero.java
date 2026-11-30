public class CreadorArquero extends CreadorPersonaje {

    @Override
    public Personaje crearPersonaje(String nombre) {
        Personaje personaje = new Arquero(nombre);
        personaje.setArma(new Arma("Arco largo", 20));
        return personaje;
    }
}
