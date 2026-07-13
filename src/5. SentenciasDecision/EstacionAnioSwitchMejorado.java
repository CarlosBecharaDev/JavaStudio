import java.util.Scanner;

public class EstacionAnioSwitchMejorado {
    public static void main(String[] args) {
        var sc = new Scanner(System.in);

        System.out.print("Ingresa el valor de un mes (entre 1 y 12): ");
        var mes = Integer.parseInt(sc.nextLine());

        var estacion = switch(mes) {
            case 1, 2, 12 -> "invierno";
            case 3, 4, 5 -> "Primavera";
            case 6, 7, 8 -> "Verano";
            case 9, 10, 11 -> "Otoño";
            default -> "Estacion invalida";
        };

        System.out.printf("La estacion para el mes %d es %s",mes, estacion);
    }

}
