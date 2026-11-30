public abstract class Personaje {

    private String nombre;
    private String clase;
    private int vida;
    private int ataque;
    private int defensa;
    private Arma arma;

    public Personaje(String nombre, String clase, int vida, int ataque, int defensa) {
        this.nombre = nombre;
        this.clase = clase;
        this.vida = vida;
        this.ataque = ataque;
        this.defensa = defensa;
    }

    public void setArma(Arma arma) {
        this.arma = arma;
    }

    public void mostrarFicha() {
        System.out.println("=== " + nombre + " (" + clase + ") ===");
        System.out.println("Vida: " + vida + " | Ataque: " + ataque + " | Defensa: " + defensa);
        System.out.println("Arma: " + arma.getNombre() + " (daño " + arma.getDanio() + ")");
    }
}
