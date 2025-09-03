import java.util.Arrays;
import java.util.List;

public class LABSEP02 {
    public static void main(String[] args) {
        Cliente cliente = new Cliente(1, "Juan Perez", "Av. Siempre Viva 123");
        List<Integer> idsProductos = Arrays.asList(
                Integer.valueOf(1),
                Integer.valueOf(2),
                Integer.valueOf(3)
        );
        List<Integer> cantidades = Arrays.asList(
                Integer.valueOf(2),
                Integer.valueOf(1),
                Integer.valueOf(4)
        );
        Pedido pedido = new Pedido(
                cliente,
                idsProductos,
                cantidades,
                true,         
                0.15,         
                true,         
                "tarjeta"     
        );
        ProcesadorPedidos procesador = new ProcesadorPedidos();
        procesador.procesar(pedido);
    }
}
