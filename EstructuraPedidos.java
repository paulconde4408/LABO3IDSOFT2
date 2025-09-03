import java.util.Arrays;

public class EstructuraPedidos {
    public static void main(String[] args) {
        Cliente cliente = new Cliente(1, "Juan Pérez", "Av. Siempre Viva 123");

        Pedido pedido = new Pedido(
                cliente,
                Arrays.asList(1, 2, 3),     // IDs de productos
                Arrays.asList(2, 1, 4),     // Cantidades correspondientes
                true,                       // ¿Aplica descuento?
                0.15,                       // Porcentaje de descuento (15%)
                true,                       // ¿Envío express?
                "tarjeta"                   // Método de pago
        );

        ProcesadorPedidos procesador = new ProcesadorPedidos();
        procesador.procesar(pedido);
    }
}