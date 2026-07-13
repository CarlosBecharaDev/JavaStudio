public class OperadorOr {
    public static void main(String[] args) {
        System.out.println("=== Operador OR ===");
        //OR solo regresa true si uno de los 2 valores es true, si los 2 son false regresa false
        boolean a = false, b = true;
        var resultado = a || b;
        System.out.println("El resultado es : " + resultado);
    }

}
