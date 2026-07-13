import java.util.Scanner;

public class IntroducirValores {
    public static void main(String[] args) {
    // Introducir valores a un arreglo
    var sc = new Scanner(System.in);

    //declarar el arreglo
    System.out.print("Proporciona el largo del arreglo: ");
    var largoArreglo = Integer.parseInt(sc.nextLine());
    //creamos el arreglo
    var enteros = new int[largoArreglo];
    //solicitar los valores del arreglos
    for(var i = 0;i < largoArreglo; i++){
        System.out.println("Proporciona el valor entero para el indice ["+i+"] = ");
        enteros[i] = Integer.parseInt(sc.nextLine());
    }
    for (var i = 0;i < enteros.length; i++)
        System.out.println("Valor "+ (i+1)+" = " + enteros[i]);
    
    }
}
