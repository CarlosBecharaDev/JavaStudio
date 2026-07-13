public class FuncionesRecursivas {
    // imprimir 1 al 5 usando una funcion recursiva
    // funciones recursivas
    static void funcionesRecursiva(int numero){
        //caso base
        if (numero == 1) {
            System.out.println(numero + " ");
        }else {
            // caso recursivo
            funcionesRecursiva(numero - 1);
            System.out.println(numero + " ");
        }
    }
    public static void main(String[] args) {
        funcionesRecursiva(10);
    }
}
