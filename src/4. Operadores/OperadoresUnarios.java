public class OperadoresUnarios {
    public static void main(String[] args) {
        System.out.println("===== Operadores unarios =====");

        int a = 3, b = -2, resultado;
        var c = true;

        //operador unario +
        resultado = +a;
        System.out.println("Resultado +a = " + resultado);

        //operador uario -
        resultado = -a;
        System.out.println("Resultado -a = " + resultado);

        //operadores unario de incremento/decrementto
        //pre-incremento
        a = 3;
        resultado = ++a;//primero se incrementa el valor
        System.out.println("Resultado ++a = " + resultado);
        System.out.println("a ya se incremento = "+ a);

        //pre-decremento
        b = -2;//primero se incrementa y despues se usa el valor
        resultado = --b;
        System.out.println("Resultado --a = " + resultado);
        System.out.println("aqui b ya se decremento = " + b);

        //post-incremento
        a = 3;//primero se usa el valor y despues se incrementa
        resultado = a++;
        System.out.println("Resultado a++ = " + resultado);
        System.out.println("a en este momento se incrementa = " + resultado);

        //post-decremento
        b = 2;
        resultado = b--; //Primero se usa el valor y despues se incrementa
        System.out.println("Resultado b-- = " + resultado);
        System.out.println("Resultado donde ya se aplica el post decremento = " + b);

    }

}
