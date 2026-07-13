import java.util.Scanner;

public class RecetasCocina {
    public static void main(String[] args) {
        var sc = new Scanner(System.in);
        System.out.println("====== RECETAS DE COCINA ======");
        System.out.print("Ingresa el nombre de la receta: ");
        var nombre = sc.nextLine();
        System.out.print("Ingresa los ingredientes: ");
        var ingredientes = sc.nextLine();
        System.out.print("Ingresa el tiempo de preparacion (min): ");
        var tiempo = Integer.parseInt(sc.nextLine());
        System.out.print("Ingresa la dificultad: ");
        var dificultad = sc.nextLine();

        //mostrar en pantalla la informacion
        System.out.println("\n ====== RECETAS DE COCINA ======");
        System.out.println("\tNombre receta: " + nombre);
        System.out.println("\tIngredientes: " + ingredientes);
        System.out.println("\tTiempo de preparacion: " + tiempo);
        System.out.println("\tDificultad: " + dificultad);
    }
}
