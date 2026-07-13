public class MatricesSintaxisSimplificada {
    public static void main(String[] args) {
        var matriz = new int [][]{
            {100,200,300},
            {400,500,600}
    };

    //Recorrer una matriz
    //Ciclo externo. Recorre las filas
    for (var fil = 0; fil < matriz.length; fil++){
        //2. Ciclo interno. recorre las columnas
        for (var col = 0; col < matriz[fil].length; col++){
            System.out.println("Valor [" + fil + "][" + col + "] = " + matriz[fil][col]);
        }
    }
    }

}
