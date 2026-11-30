public class Comprobante {

    private static int contador = 1;

    private String numero;
    private String medio;
    private double montoOriginal;
    private double comision;

    public Comprobante(String medio, double montoOriginal, double comision) {
        this.numero = String.format("COMP-%04d", contador);
        contador++;
        this.medio = medio;
        this.montoOriginal = montoOriginal;
        this.comision = comision;
    }

    public double getTotal() {
        return montoOriginal + comision;
    }

    public void mostrar() {
        System.out.println("=== Comprobante " + numero + " ===");
        System.out.println("Medio: " + medio);
        System.out.println("Monto: " + montoOriginal + " | Comisión: " + comision + " | Total: " + getTotal());
    }
}