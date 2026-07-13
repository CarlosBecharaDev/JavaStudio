import java.util.Scanner;

public class CajeroAutomatico {
    public static void main(String[] args) {
        var sc = new Scanner(System.in);
        Double saldo = 1000.00;
        var salir = false;

        while (!salir) {
            System.out.print("""
                    \n*** Bienvenido a el BancoLigan ***
                    1. Consultar saldo.
                    2. Despositar
                    3. Retirar
                    4. Salir
                    Selecciona una opcion:""");
                    var opcion = sc.nextInt();

            if (opcion == 1) {
                System.out.printf("Tu saldo disponible es de $%.2f%n", saldo);

            }else if (opcion == 2){
                System.out.print("Ingrese el monto a despositar: ");
                Double deposito = sc.nextDouble();
                saldo += deposito;
                System.out.printf("%nSu saldo actual es de $%.2f%n", saldo);

            }else if (opcion == 3){
                System.out.print("Ingrese el monto a retirar: ");
                Double retiro = sc.nextDouble();
                if (retiro > saldo) {
                    System.out.printf("%nTu saldo es de $%.2f,No tiene saldo suficiente para retirar $%.2f%n", saldo, retiro);
                }else {
                    saldo -= retiro;
                    System.out.printf("%nTu saldo despues de retirar $%.2f es de $%.2f%n", retiro, saldo);
                }

            }else if (opcion == 4){
                System.out.println("Saliendo del sistema....");
                salir = true;

            }else 
                System.out.println("Ingresa una opcion valida");
        }
    }

}
