import java.util.Scanner;

public class FuncionSumar {
    static int sumar (int a, int b){
        int resultado = a + b;
        return resultado;
    };
    public static void main(String[] args) {
        int a ,b;
        var sc = new Scanner(System.in);

        System.out.println("Ingrese el primer dato: ");
        a = Integer.parseInt(sc.nextLine());
        System.out.println("Ingrese el segundo dato: ");
        b = Integer.parseInt(sc.nextLine());

        int resultadoFuncion = sumar(a, b);

        System.out.println("EL resultado es: " + resultadoFuncion);
    }
}
