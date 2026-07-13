public class MetodosCadenas {
    public static void main(String[] args) {
        //Metodos de cadenas
        var cadena1 = "Hola Mundo";

        //obtener el largo de una cadena
        var largoCadena = cadena1.length();
        System.out.println("largo de una cadena = " + largoCadena);

        //remplaza caracteres
        var remplazarCaracteres = cadena1.replace('o', 'a');
        System.out.println("Remplazar caracteres = " + remplazarCaracteres);

        //covertir una cadena en mayusculas
        var mayusculas = cadena1.toUpperCase();
        System.out.println("Mayusculas = " + mayusculas);

        //convertir una cadena en minusculas
        System.out.println("Minusculas = " + cadena1.toLowerCase());

        //Eliminar espacios del comienzo y final de una cadena
        var cadena2 = " Leo reyes  ";
        System.out.println("eliminar espacios = " + cadena2.trim());
    }

}
