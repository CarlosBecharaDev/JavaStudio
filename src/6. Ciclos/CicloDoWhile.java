public class CicloDoWhile {
    public static void main(String[] args) {
        System.out.println("*** Ciclo do-while ***");

        var contador = 0;
        do {
            System.out.println(contador++);
        }while(contador <= 3);

        System.out.println( "*** Numeros inversos ***");
        contador = 10;
        do {
            System.out.print(contador-- + " ");
        }while(contador > 0);
    }

}
