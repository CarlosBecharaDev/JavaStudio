import java.util.Scanner;

public class SIstemaCalificaciones {
    public static void main(String[] args) {
        System.out.println("*** Sistema de calificacion que convierte un numero en una letra ***");

        var sc = new Scanner(System.in);

        System.out.print("Ingrese su calificacion ente 0 y 10: ");
        var calificacion = Double.parseDouble(sc.nextLine());

        var letra = "";

        if (calificacion >= 9 && calificacion <= 10) 
            letra = "A";
        else if (calificacion >= 8 && calificacion <= 9)
            letra = "B";
        else if (calificacion >= 7 && calificacion <= 8)
            letra = "C";
        else if (calificacion >= 6 && calificacion <= 7)
            letra = "D";
        else if (calificacion >= 0 && calificacion <= 6)
            letra = "F";
        else
            letra = "Valor desconocido";

        System.out.println("SU CALIFICACION " + calificacion + " CORRESPONDE A LA LETRA " + letra);
    }

}

