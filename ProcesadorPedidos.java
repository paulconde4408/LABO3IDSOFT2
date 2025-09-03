import java.util.List;
public class ProcesadorPedidos {
    private PagoProcessor pagoProcessor = new PagoProcessor();
    private InventarioService inventarioService = new InventarioService();
    private EmailService emailService = new EmailService();
    public void procesar(Pedido pedido) {
        double total = calcularTotal(pedido.getIdsProductos(), pedido.getCantidades(),
                pedido.tieneDescuento(), pedido.getPorcentajeDescuento());
        if (pedido.esEnvioExpress()) {
            total += 10.0;
        }
        pagoProcessor.procesarPago(pedido.getMetodoPago());
        emailService.enviarConfirmacion(pedido.getCliente(), total);
        inventarioService.actualizarInventario(pedido.getIdsProductos(), pedido.getCantidades());
    }
    public double calcularTotal(List<Integer> idsProductos, List<Integer> cantidades,
                                boolean descuento, double porcentajeDescuento) {
        double total = 0;
        for (int i = 0; i < idsProductos.size(); i++) {
            double precio = obtenerPrecioProducto(idsProductos.get(i));
            total += precio * cantidades.get(i);
        }
        if (descuento) {
            total -= total * porcentajeDescuento;
        }
        return total;
    }
    private double obtenerPrecioProducto(int idProducto) {
        // Simulación de base de datos
        return idProducto * 10.0;
    }
}