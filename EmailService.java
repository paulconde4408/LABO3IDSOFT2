public class EmailService {

    public void enviarConfirmacion(Cliente cliente, double total) {
        System.out.println("Enviando email a: " + cliente.getNombre());
        System.out.println("Direccion de envio: " + cliente.getDireccion());
        System.out.println("Total: $" + total);
    }
}
