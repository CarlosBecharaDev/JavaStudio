import java.util.Scanner;

public class IntroducirValores {
    public static void main(String[] args) {
        int filas,columnas;

        var sc = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de filas: ");
        filas = Integer.parseInt(sc.nextLine());
        System.out.print("Ingrese la cantidad de colunas: ");
        columnas = Integer.parseInt(sc.nextLine());

        var matriz = new int [filas][columnas];

        for(int fil = 0;fil < filas; fil++){
            for(int col = 0 ; col < columnas; col++){
                System.out.print("Ingrese el valor para [" + fil + "][" + col + "] = ");
                matriz[fil][col] = Integer.parseInt(sc.nextLine());
            }
        }
        for(int fil = 0;fil < filas; fil++)
            for(int col = 0; col < columnas; col++){
            System.out.println("\nMatriz [" + fil + "][" + col + "] = " + matriz[fil][col]);
        }
        
    }

}
