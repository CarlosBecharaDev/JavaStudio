public class SumaAcumulativa {
    public static void main(String[] args) {
        System.out.println("*** Suma Acumulativa ***");

        final var MAXIMO = 5;
        var acumuladorSuma = 0;

        //iterar los valores 
        var numero = 1;
        while (numero <= MAXIMO){
            //imprimir el proceso de las sumas
            System.out.print("(acumuladorSuma + numero) -> " + acumuladorSuma + " + " + numero + " = ");

            //relizar la suma acumulativa
            acumuladorSuma += numero++;
            //imprimir el resultado de cada iteracion
            System.out.println(acumuladorSuma);

        }
        System.out.println("La suma de los primeros " + MAXIMO + " numeros es: " + acumuladorSuma);

    }

}
