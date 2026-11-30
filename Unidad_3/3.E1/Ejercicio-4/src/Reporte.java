import java.util.ArrayList;
import java.util.List;

public class Reporte {

    private String titulo;
    private String[] encabezados;
    private List<String[]> filas;

    public Reporte(String titulo, String[] encabezados) {
        this.titulo = titulo;
        this.encabezados = encabezados;
        this.filas = new ArrayList<>();
    }

    public void agregarFila(String... fila) {
        filas.add(fila);
    }

    public String getTitulo() {
        return titulo;
    }

    public String[] getEncabezados() {
        return encabezados;
    }

    public List<String[]> getFilas() {
        return filas;
    }
}
