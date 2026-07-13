import java.util.Scanner;

public class SistemaAdministracionCuentas {
    public static void main(String[] args) {

        var salir = false;

        while (!salir) {

        System.out.println("\n*** Bienvenido al sistema de gestion de cuenta ***");
        System.out.println("1. Crear cuenta");
        System.out.println("2. Eliminar cuenta");
        System.out.println("3. Salir");
        System.out.println("Seleccione una opcion:");
        int opcion = Integer.parseInt(new Scanner(System.in).nextLine());

            switch (opcion) {
                case 1 -> System.out.println("Creando su cuenta.....");
                case 2 -> System.out.println("Eliminando su cuenta...");
                case 3 -> {System.out.println("Saliendoo...");
                    salir = true;
                }
                default-> System.out.println("opcion invalida");
            }
        }
    }

}
