public class FormateoCadenas {
    public static void main(String[] args) {
        System.out.println("Formateo de cadenas");
        var nombre = "Matias";
        var edad = 35;
        var salario = 21000.50;

        //string.format
        var mensaje = String.format("Nombre: %s, Edad: %d, Salario: $%.2f", nombre, edad, salario);
        System.out.println(mensaje);

        //system.out.printf
        System.out.printf("Nombre: %s, Edad: %d, Salario: $%.2f", nombre, edad, salario);

        //Formateo utilizando text block
        mensaje = """
                \n === Informacion === \s
                \tNombre: %s
                \tEdad: %d años
                \tSalario: $%.2f
                
                """.formatted(nombre, edad, salario);
        System.out.println(mensaje);

        // formateo ultilizando text block directamente en printf
        var id = 9;
        System.out.printf("""
                \n === Informacion === \s
                \tNombre: %s
                \tId: %04d
                \tEdad: %d años
                \tSalario: $%.2f
                
                """,nombre, id, edad, salario);
    }
}
