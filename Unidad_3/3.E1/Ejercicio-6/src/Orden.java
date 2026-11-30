public class Orden {

    private String cliente;
    private double monto;
    private String medioPago;

    public Orden(String cliente, double monto, String medioPago) {
        this.cliente = cliente;
        this.monto = monto;
        this.medioPago = medioPago;
    }

    public String getCliente() {
        return cliente;
    }

    public double getMonto() {
        return monto;
    }

    public String getMedioPago() {
        return medioPago;
    }
}
