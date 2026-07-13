public class ArregloSintaxisSimplificada {
    public static void main(String[] args) {
        // int[] enteros = {100,200,300,400,500};
        var enteros = new int[]{100,200,300,400,500};

        //interar los elementos
        for (int i = 0; i <= enteros.length; i++){
            System.out.println("Valor" + (i+1) + " = " + enteros[i]);
        }
    }


}
