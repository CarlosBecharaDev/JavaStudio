public class BusquedaSubcadenas {
    public static void main(String[] args) {
        //buscar subcadena
        //indesOf - devulve el indice de la primera aparicion de la subcadena

        var cadena1 = "hola mundo";
        // subcadena a buscar "hola"
        var indice1 = cadena1.indexOf("hola");
        System.out.println("indice 1 = " + indice1);

        //subcadena a busccar "mundo"
        //lasIndexOf - devuelve el inicio de la ultima aparicion de la subcadena
        var indice2 = cadena1.lastIndexOf("mundo");
        System.out.println("indice 2 = " + indice2);

        //subcadena no encontrada devulve -1
        var indice3 = cadena1.indexOf("JAVA");
        System.out.println("indice 3 = " + indice3);
    }

}
