public class TiendaEnLinea {
    public static void main(String[] args) {
        //Tienda online 
        //Detalles de los productos
        String nombreProducto = "Camiseta";
        int precioProducto = 20000;
        int cantidadDisponible = 100;
        boolean hasDisponible = true;

        System.out.println("------ TIENDA ONLINE ------");
        System.out.println("Producto = " + nombreProducto);
        System.out.println("Precio = " + precioProducto);
        System.out.println("Cantidad Disponible = " + cantidadDisponible);
        System.out.println("Esta a la venta = " + hasDisponible);

        //Nuevo Producto
        nombreProducto = "Pantalon";
        precioProducto = 150000;
        cantidadDisponible = 0;
        hasDisponible = false;

        System.out.println("--------------------------");
        System.out.println("Producto = " + nombreProducto);
        System.out.println("Precio = " + precioProducto);
        System.out.println("Cantidad Disponible = " + cantidadDisponible);
        System.out.println("Esta a la venta = " + hasDisponible);
    }

}
