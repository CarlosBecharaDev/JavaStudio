import java.util.Scanner;

public class EstacionAnio {
    public static void main(String[] args) {
        var sc = new Scanner(System.in);

        System.out.print("Ingresa el valor de un mes (entre 1 y 12): ");
        var mes = Integer.parseInt(sc.nextLine());

        if (mes == 1 || mes == 2 || mes == 12) 
            System.out.println("Estacion invierno");
        else if (mes == 3 || mes == 4 || mes == 5)
            System.out.println("Estacion primavera");
        else if (mes == 6 || mes == 7 || mes == 8)
            System.out.println("Estacion verano");
        else if (mes == 9 || mes == 10 || mes == 11)
            System.out.println("Estacion otoño");
        else 
            System.out.println("Estacion desconocida");
        
    }
}
