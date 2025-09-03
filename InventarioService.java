import java.util.List;

public class InventarioService {

    public void actualizarInventario(List<Integer> idsProductos, List<Integer> cantidades) {
        for (int i = 0; i < idsProductos.size(); i++) {
            System.out.println("Actualizando inventario: Producto " + idsProductos.get(i) +
                    ", reducido en " + cantidades.get(i) + " unidades");
        }
    }
}
