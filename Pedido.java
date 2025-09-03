import java.util.List;
public class Pedido {
    private Cliente cliente;
    private List<Integer> idsProductos;
    private List<Integer> cantidades;
    private boolean descuento;
    private double porcentajeDescuento;
    private boolean envioExpress;
    private String metodoPago;
    public Pedido(Cliente cliente, List<Integer> idsProductos, List<Integer> cantidades,
                  boolean descuento, double porcentajeDescuento,
                  boolean envioExpress, String metodoPago) {
        this.cliente = cliente;
        this.idsProductos = idsProductos;
        this.cantidades = cantidades;
        this.descuento = descuento;
        this.porcentajeDescuento = porcentajeDescuento;
        this.envioExpress = envioExpress;
        this.metodoPago = metodoPago;
    }
    public Cliente getCliente() {
        return cliente;
    }
    public List<Integer> getIdsProductos() {
        return idsProductos;
    }
    public List<Integer> getCantidades() {
        return cantidades;
    }
    public boolean tieneDescuento() {
        return descuento;
    }
    public double getPorcentajeDescuento() {
        return porcentajeDescuento;
    }
    public boolean esEnvioExpress() {
        return envioExpress;
    }
    public String getMetodoPago() {
        return metodoPago;
    }
}