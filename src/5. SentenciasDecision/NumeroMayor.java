import java.util.Scanner;

public class NumeroMayor {
    public static void main(String[] args) {
        System.out.println("=== calcular numero mayor ===");

        var sc = new Scanner(System.in);

        System.out.print("Ingrese el primer numero entero: ");
        var n1 = Integer.parseInt(sc.nextLine());

        System.out.print("Ingrese el segundo numero entero: ");
        var n2 = Integer.parseInt(sc.nextLine());
        
        // OPERADOR TERNARIO
        var numeroMayor = (n1 > n2) ? "El numero mayor es " + n1 : "El numero mayor es "+ n2;

        System.out.println(numeroMayor);
    }

}
