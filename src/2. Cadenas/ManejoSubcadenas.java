public class ManejoSubcadenas {
    public static void main(String[] args) {
        //subcadenas
        //substring (inicio, fin(sin incluirlo))
        var cadena1 = "hola mundo";
        System.out.println("cadena 1 = " + cadena1);

        //subcadenas
        var subCadena1 = cadena1.substring(0, 4);
        System.out.println("subcadenas = " + subCadena1);

        var subCadena2 = cadena1.substring(5);
        System.out.println("subcadena 2 = " + subCadena2);
    }

}
