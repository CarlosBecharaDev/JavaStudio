import java.util.Scanner;

public class ValorDentroRango {
    public static void main(String[] args) {
        final var VALOR_MAXIMO = 5;
        final var VALOR_MINIMO = 0;
        
        System.out.print("ingrese un valor entre 0 y 5: ");
        var dato = Integer.parseInt(new Scanner(System.in).nextLine());

        //verificar que este en el rango
        var estaEnRango = dato >= VALOR_MINIMO && dato <= VALOR_MAXIMO;
        System.out.println("Esta dentro del rango? " + estaEnRango);
    }

}
