public class TiposDatos {
    public static void main(String[] args) {
        //tipos de datos en java
        //enteros(su valos por def es 0)
        byte tipoByte = 127;
        System.out.println("tipo byte:" + tipoByte);
        short tipoShort = 32000;
        System.out.println("tipo short: " + tipoShort);
        int tipoInt = 2147483647;
        System.out.println("tipo int: " + tipoInt);
        long tipoLong = 987654321098765432L;
        System.out.println("tipo long: " + tipoLong);
        
        //punto flotante(su valos por def es 0.0)
        float tipoFLoat = 3.14F; // F o f para indicar que es tipo float
        System.out.println("tipo float: " + tipoFLoat);
        double tipoDouble = 3.1315D; // D o d para indicar que es tipo double(opcional)
        System.out.println("tipo double: " + tipoDouble);

        //caracter(su valor por def es'\u0000' )
        char tipoChar = 'A'; // caracteres del juego unicode
        System.out.println("tipo char: " + tipoChar);
        tipoChar = 65; //corresponde a la letra A en el juego de caracteres unicode
        System.out.println("tipo char: " + tipoChar);
        tipoChar = '@';
        System.out.println("tipo char: " + tipoChar);

        //Boolean(su valor por def es false)
        boolean tipoBoolean = true;
        System.out.println("tipo boolean: " + tipoBoolean);
        tipoBoolean = false;
        System.out.println("tipo boolean: " + tipoBoolean);

        //tipos object(referecnia)
        String nombre = null;// ausencia de una referencia de un objeto
        System.out.println("nombre: " + nombre);
        nombre = "juan";
        System.out.println("nombre: " + nombre);
    }

}
