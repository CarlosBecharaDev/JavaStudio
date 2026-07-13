public class ConcatenacionCadenas {
    public static void main(String[] args) {
        var nombre = "Rafa";
        var apellido = "Perez";
        var nombreCompleto = nombre + " " + apellido;

        System.out.println(nombreCompleto);

        //mas formas de concatenacion
    
        var cadena1 = "hola";
        var cadena2 = "mundo";
        var cadena3 = cadena1 + " " + cadena2;
        System.out.println("cadena 3 usando + = " + cadena3);
        
        //metodo concat
        cadena3 = cadena1.concat(" ").concat(cadena2);
        System.out.println("cadena 3 usando concat = " + cadena3);

        //metodoBuilder
        var constructorCadenas = new StringBuilder();
        constructorCadenas.append(cadena1);
        constructorCadenas.append(" ");
        constructorCadenas.append(cadena2);
        var resultado = constructorCadenas.toString();

        System.out.println("constructor de cadenas usanddo StringBuilder = " + resultado);

        //stringBuffer
        var stringBuffer = new StringBuffer();
        stringBuffer.append(cadena1).append(" ").append(cadena2);
        resultado = stringBuffer.toString();
        System.out.println("resultado stringBuffer = " + resultado);

        //join
        resultado = String.join(" ", cadena1, cadena2, "Adios");
        System.out.println("resultado usando join = " + resultado);
    }

}
