public class OperadorAnd {
    public static void main(String[] args) {
        System.out.println("=== OPERADOR AND ===");
        boolean a = true, b = false;

        // AND solo regresa true si los dos son true, lo demas simpre va a ser false

        var resultado = a && b;
        System.out.println("El resultado es: " + resultado);
    }

}
