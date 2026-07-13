import java.util.Scanner;

public class SistemaDeEnvios {
    public static void main(String[] args) {
        var sc = new Scanner(System.in);
        System.out.println("*** Calculo del costo de envio de un paquete por kilogramo y destino ***");

        final var NACIONAL = 10;
        final var INTERNACIONAL = 20;

        System.out.print("Ingrese el tipo de envio nacional o internacional: ");
        var envio = sc.nextLine().trim().toLowerCase();

        System.out.print("Ingrese el peso de su paquete en kilogramos: ");
        var peso = Double.parseDouble(sc.nextLine());

        Double costoEnvio = switch (envio){
            case "nacional" -> peso * NACIONAL;
            case "internacional" -> peso * INTERNACIONAL;
            default -> {
                System.out.println("Destino invalido. ingresa nacional o internacional");
                yield null;
            }
        };

        if (costoEnvio != null) {
            System.out.printf("""
                %nEl peso del paquete es: %.2f
                El tipo de envio es: %s
                Costo del envio: $%.2f
                """,peso, envio, costoEnvio);
        }
    }
}
