import java.util.Scanner;

public class FuncionPar {
    static boolean esPar(int numero){
        return (numero % 2 == 0)? true : false;
    }
    public static void main(String[] args) {
        System.out.println("Proporciona un valor numerico: ");
        int numero = Integer.parseInt(new Scanner(System.in).nextLine());

        System.out.println("numero par? " + esPar(numero));
    }

}
