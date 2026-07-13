import java.util.Scanner;

public class CasaDeLosEspejos {
    public static void main(String[] args) {
        var sc = new Scanner(System.in);

        System.out.println("== Casa de los espejos ==");
        System.out.print("Cuantos años tienes? ");
        var edad = Integer.parseInt(sc.nextLine());

        System.out.print("Te da miedo la oscuridad? (true/false) ");
        var miedoOscuridad = Boolean.parseBoolean(sc.nextLine());

        if (!miedoOscuridad && edad >= 10) {
            System.out.println("Bienvenido a la casa de los espejos");
        }else {
            System.out.println("Lo siento no puedes entrar a la casa de los espejos");
        }
    }

}
