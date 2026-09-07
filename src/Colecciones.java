import java.util.Arraylist;
import java.util.Scanner;

public class Colecciones {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Todo funcionando");

        boolean mostrar_menu = true;
        while (mostrar_menu){
            
            System.out.println("1.- Conociendo Arrays");
            System.out.println("2.- Conociendo Arraylist");
            System.out.println("3.- Salir");
            
            
            switch () {
                case value:
                    
                    break;
            
                default:
                    break;
            }
        }

        String[] alumnos = new String[3];
        alumnos[0] = "Benjamin Dietert";
        alumnos[1] = "Brayan Cardenas";
        alumnos[2] = "Franco Miranda";

        Integer[] edades = new Integer[3];
        edades[0] = 18;
        edades[1] = 19;
        edades[2] = 19;

        for (int i = 0; i < edades.length; i++) {
            System.out.println("Nombre alumnos: " + alumnos[i] + " Edades: " + edades[i]);
        }
    }
}
