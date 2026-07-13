import java.util.Scanner;

public class SistemaTiendaEnLinea {
    public static void main(String[] args) {
        var sc = new Scanner(System.in);

        final var montoMinimo = 1000;
        System.out.println("=== Tienda online con descuentos ===");

        System.out.print("Cual fue el monto de tu compra? ");
        var montoCompra = Float.parseFloat(sc.nextLine());

        System.out.print("Eres miembro de la tienda? (true/false) ");
        var esMiembro = Boolean.parseBoolean(sc.nextLine());

        // Descuento del 10 %
        if (esMiembro && montoCompra > montoMinimo) {
            System.out.println("\nFelicidades, Usted obtiene un descuento del 10% ");

            var descuento = montoCompra * 0.10;
            var precioTotal = montoCompra - descuento;

            System.out.printf("""
                    Monto de la compra: $%.2f
                    Monto del descuento: $%.2f
                    Monto final de la compra con descuento: $%.2f
                    """,montoCompra,descuento,precioTotal);

        // Descuento del 5%
        }else if (esMiembro) { 
            System.out.println("\nFelicidades, Usted obtiene descuento del 5%");

            var descuento = montoCompra * 0.05;
            var precioTotal = montoCompra - descuento;

            System.out.printf("""
                    Monto de la compra: $%.2f
                    Monto del descuento: $%.2f
                    Monto final de la compra con descuento: $%.2f
                    """,montoCompra,descuento,precioTotal);

        // No obtiene descuento
        }else {
            System.out.println("\nSu descuento es de 0% Te invitamos a ser miembro de la tienda");
            var descuento = montoCompra * 0.00;
            var precioTotal = montoCompra - descuento;

            System.out.printf("""
                    Monto de la compra: $%.2f
                    Monto del descuento: $%.2f
                    Monto final de la compra con descuento: $%.2f
                    """,montoCompra,descuento,precioTotal);
        }

    }

}
