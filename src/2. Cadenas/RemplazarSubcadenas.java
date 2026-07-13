public class RemplazarSubcadenas {
    public static void main(String[] args) {
        //cadena original
        var cadena = "hola mundo";
        System.out.println("cadena original = " + cadena);

        //remplazar "hola" por "como estan"
        var nuevaCadena = cadena.replace("hola", "como estan");
        System.out.println("nueva cadena = " + nuevaCadena);

        //reemplazar "mundo" por "a todos"
        nuevaCadena = cadena.replace("mundo", "a todos");
        System.out.println("nueva cadena = " + nuevaCadena);
    }

}
