import java.util.Random;

public class NumerosAleatorios {
    public static void main(String[] args) {
        System.out.println("=== NUMEROS ALEATORIOS ===");
        var random = new Random();

        //generar numero alt entre 0 y 10
        var numeroAleatorio = random.nextInt(10)+1;// el +1 es porque no se incluye el numero completo osea que seria un 9 sin el +1
        System.out.println("Numero aleatorio entre 0 y 10:" + numeroAleatorio);

        //generar numero flotante entre 0.0 y 1.0
        var numeroAleatorioFloat = random.nextFloat();
        System.out.println("Flotante aleatorio: " + numeroAleatorioFloat);

        // Simular lanzamiento de un dado
        var dado = random.nextInt(6)+1;
        System.out.println("Resultado de dado: " + dado);
    }
}
