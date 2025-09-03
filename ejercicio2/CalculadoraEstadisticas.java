public class CalculadoraEstadisticas {
    public double calcularMedia(double[] numeros) {
        double suma = 0;
        for (double numero : numeros) {
            suma += numero;
        }
        return suma / numeros.length;
    }
    public double calcularVarianza(double[] numeros, double media) {
        double sumaCuadrados = 0;
        for (double numero : numeros) {
            sumaCuadrados += Math.pow(numero - media, 2);
        }
        return sumaCuadrados / numeros.length;
    }
    public double calcularDesviacionEstandar(double varianza) {
        return Math.sqrt(varianza);
    }
    public void imprimirEstadisticas(double[] numeros) {
        double media = calcularMedia(numeros);
        double varianza = calcularVarianza(numeros, media);
        double desviacion = calcularDesviacionEstandar(varianza);
        System.out.println("Media: " + media);
        System.out.println("Varianza: " + varianza);
        System.out.println("Desviacion estandar: " + desviacion);
    }
}