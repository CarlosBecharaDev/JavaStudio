public class SumaDiagonal {
    public static void main(String[] args) {
        var matriz = new int [][]{{100,200,300},{400,500,600},{700,800,900}};
        var sumaAcumulativa = 0;
        for(var fil = 0;fil < matriz.length;fil++){
            for(var col = 0; col < matriz[fil].length;col++){
                if (col == fil) {
                    sumaAcumulativa += matriz[fil][col];
                }  
            }  
        }
        System.out.println("La suma de la matrix diagonial es: " + sumaAcumulativa);
    }

}
