import java.util.Scanner;

public class Main {
    public static void main(String[] args) { //solo miembros de la clase lo pueden invocar
        mostrarMenu();
    }

    static void mostrarMenu(){
        String opcion_elegida;
        Scanner scanner = new Scanner(System.in);

        System.out.println("Bienvenido al mundo de westeros");

        Personaje personaje_jugador = new Personaje();
        boolean iniciar_menu = true;

        while (iniciar_menu) {
            System.out.println("1.- Crear personaje");
            System.out.println("2.- Ver personaje");
            System.out.println("3.- Salir");
            System.out.println("Porfavor ingrese una opcion: ");
            opcion_elegida = scanner.nextLine();

            System.out.println("La opcion seleccionada por el usuario es: " + opcion_elegida);

            //sirve para hacer acciones en funcion de un valor o sus posibles valores
            switch (opcion_elegida) { //estructura switch no permite condiciones logicas (||-&&-!)
                case "1":
                    System.out.println("Creacion de personaje");
                    
                    System.out.println("Como llamaras a tu personaje?: ");
                    personaje_jugador.nombre = scanner.nextLine();

                    System.out.println("Cual es el apellido de tu personaje: ");
                    personaje_jugador.apellido = scanner.nextLine();

                    System.out.println("Indique la vida de su personaje: ");
                    //ya no lo haremos asi, pq es inseguro
                    // personaje_jugador.vida = Integer.parseInt(scanner.nextLine());
                    personaje_jugador.setearVida(Integer.parseInt(scanner.nextLine()));

                    System.out.println("Indique la edad del personaje: ");
                    personaje_jugador.ingresarEdad(Integer.parseInt(scanner.nextLine()));
                    
                    break;
                case "2":
                    System.out.println("Ver personaje");

                    System.out.println("Nombre: " + personaje_jugador.nombre);
                    System.out.println("Apellido: " + personaje_jugador.apellido);
                    System.out.println("Vida: " + personaje_jugador.verVida());
                    System.out.println("Edad: " + personaje_jugador.verEdad());
                    break;
                case "3":
                    System.out.println("Gracias por jugar");
                    iniciar_menu = false;
                    break;
                default:
                    System.out.println("Porfavor ingrese una de las opciones permitidas");
                    break;
            }
        
        }
    }


}   
