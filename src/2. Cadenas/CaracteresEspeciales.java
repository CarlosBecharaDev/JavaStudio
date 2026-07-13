public class CaracteresEspeciales {
    public static void main(String[] args) {
        //caracteres especiales
        //\n - imprimir un salto de linea
        var cadena1 = "Hola \n mundo";
        System.out.println("cadena1 = " + cadena1);

        //\t - agregar un tabulador
        var cadena2 = "\thola\tMundo";
        System.out.println("cadena 2 = " + cadena2);

        // \' - agrega una comilla simple
        var cadena3 = "Hola \' Mundo";
        System.out.println("cadena 3 = " + cadena3);

        // \" - agregar comillas dobles
        var cadena4 = "Hola \" Mundo";
        System.out.println("cadena 4 = " + cadena4);

        // \\ - caracter de barra invertida
        var cadena5 = "hola \\ mundo";
        System.out.println("cadena 5 = " + cadena5);

    }

}
