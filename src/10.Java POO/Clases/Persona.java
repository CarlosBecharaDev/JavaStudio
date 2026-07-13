public class Persona {
    String nombre;
    String apellido;
    
    void mostrarPersona(){
        System.out.println("Nombre: " + nombre);
        System.out.println("Apellido: " + apellido);
    }

    public static void main(String[] args) {
        System.out.println("*** Crecion de clases y objetos persona ***");
        var objeto1 = new Persona();
        objeto1.nombre = "jose";
        objeto1.apellido = "Acosta";
        objeto1.mostrarPersona();

        // Creacion del objeto 2
        var objeto2 = new Persona();
        objeto2.nombre = "Manuela";
        objeto2.apellido = "Arias";
        objeto2.mostrarPersona();
    }
}
