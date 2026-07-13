import java.util.Scanner;

public class TicketVenta {
    public static void main(String[] args) {
        var sc = new Scanner(System.in);
        System.out.println("=== Generador de ticket de venta ===");

        System.out.print("Precio leche: ");
        var precioLeche = Double.parseDouble(sc.nextLine());

        System.out.print("Precio pan: ");
        var precioPan = Double.parseDouble(sc.nextLine());

        System.out.print("Precio Arroz: ");
        var precioArroz = Double.parseDouble(sc.nextLine());

        System.out.print("Precio platanos: ");
        var precioPlatanos = Double.parseDouble(sc.nextLine());

        System.out.print("Aplicar algun descuento (%)? ");
        var descuentoPorcentaje = Integer.parseInt(sc.nextLine());

        //calcular el subtotal
        var subtotal = precioLeche + precioPan + precioPlatanos + precioArroz;
        var descuento = subtotal * (descuentoPorcentaje / 100.0);

        //calcular impuestos del 16%
        var subtotalDescuento = subtotal - descuento;
        var impuestos = subtotalDescuento * 0.16;

        //calcular el costo total con los impuesto
        var costoTotal = subtotalDescuento + impuestos;

        //imprimir el ticket
        System.out.printf("""
            \n--------------------------
            |      TICKET DE VENTA    | 
            --------------------------
            |Subtotal: $%.2f        |
            |Descuento: $%.2f (%d%%)  |
            |Impuestos(16%%): $%.2f    |
            |Total de la compra: $%.2f|
            """,subtotal,descuento,descuentoPorcentaje, impuestos, costoTotal);


    }

}
