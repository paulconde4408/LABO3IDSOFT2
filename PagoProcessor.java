public class PagoProcessor {

    public void procesarPago(String metodoPago) {
        switch (metodoPago.toLowerCase()) {
            case "tarjeta":
                System.out.println("Procesando pago con tarjeta...");
                break;
            case "paypal":
                System.out.println("Procesando pago con PayPal...");
                break;
            default:
                System.out.println("Método de pago no soportado.");
        }
    }
}