public class GeneradorEmail {
    public static void main(String[] args) {
        //datos personales
        System.out.println("----- Generador de emails -----");
        var nombre = " Ubaldo Acosta Soto ";
        var empresa = "Global Mentoring";
        var dominio = "com.mx";

        System.out.println("Nombre Usuario: " + nombre);

        //normalizar nombre
        var nombreCompleto = nombre.strip().toLowerCase();
        nombreCompleto = nombreCompleto.replace(" ", ".");
        System.out.println("Nombre usuario normalizado: " + nombreCompleto );

        //datos de la empresa
        System.out.println("");
        System.out.println("Nombre empresa: " + empresa);
        System.out.println("Extension de dominio: " + dominio);

        //normalizar email
        empresa = empresa.replace(" ", "");
        var email = "@" + empresa.toLowerCase() + "." + dominio.toLowerCase();
        System.out.println("Dominio empresa normalizado: " + email); 

        //email final
        var emailFinal = new StringBuilder();
        emailFinal.append(nombreCompleto).append(email);
        System.out.println("");
        System.out.println("Email final generado: " + emailFinal );

    

    }

}
