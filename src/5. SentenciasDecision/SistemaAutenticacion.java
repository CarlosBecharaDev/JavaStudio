import java.util.Scanner;

public class SistemaAutenticacion {
    public static void main(String[] args) {
        
        final var PASSWORD = "123";
        final var USER = "admin";

        var sc = new Scanner(System.in);

        System.out.println("Ingrese el usuario: ");
        var usuario = sc.nextLine().strip();

        System.out.println("Ingrese la contraseña: ");
        var contrasena = sc.nextLine().strip();

        if (usuario.equals(USER) && contrasena.equals(PASSWORD))
            System.out.println("Bienvenido al sistema");
        else if (!usuario.equals(USER) && !contrasena.equals(PASSWORD))
            System.out.println("usuario y password invalido");
        else if (!usuario.equals(USER))
            System.out.println("Usuario invalido");
        else
            System.out.println("Password invalido");
    }
}
