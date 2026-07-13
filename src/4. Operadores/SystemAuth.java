import java.util.Scanner;

public class SystemAuth {
    public static void main(String[] args) {
        System.out.println("==== SISTEMA DE AUTENTICACION ===");

        final var USER_DEF = "admin";
        final var PASSWORD_DEF = "123";

        var sc = new Scanner(System.in);

        System.out.print("Ingrese el usuario : " );
        var usuario = sc.nextLine().trim().toLowerCase();

        System.out.print("Ingrese la contraseña: ");
        var contrasena = sc.nextLine();

        var comparacion = usuario.equals(USER_DEF) && contrasena.equals(PASSWORD_DEF);

        System.out.println("Son iguales las credneciales ingresadas?" + comparacion);



    }

}
