import java.util.Random;
import java.util.Scanner;

public class GeneradorIDUnico {
    public static void main(String[] args) {

        var sc = new Scanner(System.in);
        var rm = new Random();

        //pedir datos al usuario
        System.out.println("====== GENERADOR DE ID UNICO ======");
        System.out.print("Ingresa tu nombre: ");
        var nombre = sc.nextLine();
        System.out.print("Ingresa tu apellido: ");
        var apellido = sc.nextLine();
        System.out.print("Ingresa tu año de nacimiento (YYYY): ");
        var anio = sc.nextLine();

        //Normalizamos los valores, le damos Formato
        var nombre2 = nombre.toUpperCase().trim().substring(0,2);
        var apellido2 = apellido.toUpperCase().trim().substring(0,2);
        var ano2 = anio.trim().substring(2,4);

        //Generar los numeros ramdon
        var id = rm.nextInt(9999) + 1;

        //mostar en pantalla con un text block
        var mensaje = """
               \n Hola %s,
                \tTu numero de indentificacion (ID) generado por el sistema es:\s
                \t%s%s%s%04d
                \tFelicidades!
               """.formatted(nombre,nombre2,apellido2,ano2,id);

        System.out.println(mensaje);
    }
}
