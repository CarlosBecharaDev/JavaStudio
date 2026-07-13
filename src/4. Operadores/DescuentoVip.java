import java.util.Scanner;

public class DescuentoVip {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Bienvenido al descuento vip ===");

        System.out.print("Indique cuantos productos compro el dia de hoy: ");
        var comprasDia = Integer.parseInt(sc.nextLine());

        System.out.print("Cuentas con la membresia de la tienda activa?(true/false)");
        boolean membresiaActiva = Boolean.parseBoolean(sc.nextLine());
        
        final var N_PRODUCTOS = 10;
        var descuentoVip = comprasDia >= N_PRODUCTOS && membresiaActiva;

        System.out.println("Su descuento es: " + descuentoVip);
    }

}
