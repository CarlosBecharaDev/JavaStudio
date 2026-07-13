public class RecorrerMatriz {
    public static void main(String[] args) {
        //Definimos la matriz
        final var FILAS = 2;
        final var COLUMNAS = 3;

        var matriz = new int [FILAS][COLUMNAS];
        //modificar los valores de la matriz
        //fila-columna
        matriz[0][0] = 100;
        matriz[0][1] = 200;
        matriz[0][2] = 300;
        matriz[1][0] = 400;
        matriz[1][1] = 500;
        matriz[1][2] = 600;

        //Recorrer una matriz
        //Ciclo externo. Recorre las filas
        for (var fil = 0; fil < FILAS; fil++){
            //2. Ciclo interno. recorre las columnas
            for (var col = 0; col < COLUMNAS; col++){
                System.out.println("Valor [" + fil + "][" + col + "] = " + matriz[fil][col]);
            }
        }
    }

}
