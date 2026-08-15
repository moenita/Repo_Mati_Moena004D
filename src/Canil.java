public class Canil {
 
    public static void main(String[] args) {
        System.out.print("Bienvenido al canil");
        
        perro perro_profe = new perro();
        perro_profe.nombre = "Gimli";
        perro_profe.edad = 6;
        perro_profe.peso = 40;
        perro_profe.tiene_vacunas = false;

        perro perro_mati = new perro();
        perro_mati.nombre = "Felipe";
        perro_mati.edad = 3;
        perro_mati.peso = 42;
        perro_mati.tiene_vacunas = true;

        perro perro_franco = new perro();
        perro_franco.nombre = "Suyai";
        perro_franco.edad = 2;
        perro_franco.peso = 39;
        perro_franco.tiene_vacunas = true;
        
        if (perro_profe.edad > 2) {

            System.out.println("El perro del profe tiene más de 2 años.");

        }
        else {

            System.out.println("El perro del profe tiene menos de 2 años.");

        }

        if (perro_profe.peso < 20) {
            
            System.out.println("Su perro es liviano");

        }

        else {
            System.out.println("Su perro esta guaton");
        }
        
        System.out.print("Gracias por su visita");

    }

}
