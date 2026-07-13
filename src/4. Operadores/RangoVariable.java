import java.util.Scanner;

public class RangoVariable {
    public static void main(String[] args) {
        var sc = new Scanner(System.in);

        System.out.print("Proporciona un dato entero: ");
        var dato = Integer.parseInt(sc.nextLine());

        //revisamos que este en el rango de entre 1 y 10 
        var estaDentroRango = dato >= 1 && dato <=10;
        System.out.println("Esta dentro del rango? (1 y 10) :" + estaDentroRango);

        //aplicamos logica inversa
        var estaFueraRango = !(dato >= 1 && dato <=10);
        System.out.println("Esta fuera del rango? (1 y 10) : " + estaFueraRango);
    }

}
