public class ComparacionCadenas {
    public static void main(String[] args) {
        
        var cadena1 = "java";
        var cadena2 = "java";
        var cadena3 = new String("java"); // al hace esto basicamente se crea un nuevo objeto en  memoria y no reutiliza el mismo objeto como lo hace la cadena1 y cadena2


        //comparar por la referencia de memoria

        System.out.print("la cadena 1 es igual a la cadena 2 por su referencia = " );
        System.out.println(cadena1 == cadena2);

        System.out.print("la cadena 1 es igual a la cadena 3 por su referecnia = ");
        System.out.println(cadena1 == cadena3);

        //comprara cadenas por su contenido

        System.out.println("la cadena 1 contiene el mismo contenido que la cadena 3 = ");
        System.out.println(cadena1.equals(cadena3));
    }

}
