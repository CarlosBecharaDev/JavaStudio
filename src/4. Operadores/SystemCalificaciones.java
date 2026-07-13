import java.util.Scanner;

public class SystemCalificaciones {
    public static void main(String[] args) {
        var sc = new Scanner(System.in);
        System.out.println("=== Sistema de calificaciones ===");
        System.out.print("Ingrese su nombre: ");
        var nombre = sc.nextLine();

        System.out.print("Ingrese la nota 1: ");
        var nota1 = Double.parseDouble(sc.nextLine());

        System.out.print("Ingrese la nota 2: ");
        var nota2 = Double.parseDouble(sc.nextLine());

        System.out.print("Ingrese la nota 3: ");
        var nota3 = Double.parseDouble(sc.nextLine());

        var nota = nota1 + nota2 + nota3 ;
        var promedio = nota / 3;

        System.out.printf("""
        \nEstudiante: %s
        Promedio: %.2f
        """,nombre, promedio);

        if (promedio >= 4.5) {
            System.out.println("Resultado: Excelente");
        }else if (promedio >= 4.0) {
            System.out.println("Resultado: Sobresaliente");
        }else if (promedio >= 3.0) {
            System.out.println("Resultado: Aprobado");
        }else {
            System.out.println("Resultado: Reprobado");
        }   
    }

}
