import java.util.Scanner;

public class Main {
    public static void main(String[] args) { //solo miembros de la clase lo pueden invocar
        mostrarMenu();
    }

    static void mostrarMenu(){
        
        int clase_elegida = 0;
        String opcion_elegida;
        Scanner scanner = new Scanner(System.in);

        System.out.println("Bienvenido al mundo de westeros");

        Personaje personaje_jugador = new Personaje();
        Hacker claseHacker = new Hacker();
        Programador claseProgramador = new Programador();
        GameDev claseGameDev = new GameDev();
        Ing_Ciberseguridad claseIng_Ciberseguridad = new Ing_Ciberseguridad();

        boolean iniciar_menu = true;

        while (iniciar_menu) {
            System.out.println("1.- Selecciona tu tipo de personaje");
            System.out.println("2.- Crear personaje");
            System.out.println("3.- Ver personaje");
            System.out.println("4.- Salir");
            System.out.println("Porfavor ingrese una opcion: ");
            opcion_elegida = scanner.nextLine();

            //sirve para hacer acciones en funcion de un valor o sus posibles valores
            switch (opcion_elegida) { //estructura switch no permite condiciones logicas (||-&&-!)
                case "1":
                    System.out.println("Tipos de personaje:");
                    System.out.println("1.-Hacker: Habilidad especial-Inteligencia");
                    System.out.println("2.-Programador: Habilidad especial-Lenguajes dominados");
                    System.out.println("3.-GameDev: Habilidad especial-Inspiracion");
                    System.out.println("4.-Ing Ciberseguridad: Habilidad especial-Proteccion");
                
                    System.out.println("Seleccion de tipo de personaje");
                    clase_elegida = (Integer.parseInt(scanner.nextLine()));
                    break;
                
                case "2":
                    System.out.println("Como llamaras a tu personaje?: ");
                    personaje_jugador.setNombre(scanner.nextLine());

                    System.out.println("Cual es el apellido de tu personaje: ");
                    personaje_jugador.apellido = scanner.nextLine();

                    System.out.println("Indique la vida de su personaje: ");
                    //ya no lo haremos asi, pq es inseguro
                    // personaje_jugador.vida = Integer.parseInt(scanner.nextLine());
                    personaje_jugador.setearVida(Integer.parseInt(scanner.nextLine()));

                    System.out.println("Indique la edad del personaje: ");
                    personaje_jugador.ingresarEdad(Integer.parseInt(scanner.nextLine()));    
                
                case "3":
                    System.out.println("Ver personaje");

                    System.out.println("Clase: " + clase_elegida);
                    System.out.println("Nombre: " + personaje_jugador.mostrarNombre());
                    System.out.println("Apellido: " + personaje_jugador.apellido);
                    System.out.println("Vida: " + personaje_jugador.verVida());
                    System.out.println("Edad: " + personaje_jugador.verEdad());
                    break;
                case "4":
                    System.out.println("Gracias por jugar");
                    iniciar_menu = false;
                    break;
                case "5":
                    testeandoCositas();
                default:
                    System.out.println("Porfavor ingrese una de las opciones permitidas");
                    break;
            }
        
        }
    }

    static void testeandoCositas(){
        System.out.println("Este es el hacker");
        Personaje hacker = new Hacker();
        hacker.trabajar();

        

        System.out.println("Este es el GameDev");
        Personaje gameDev = new GameDev();
        gameDev.trabajar();

        System.out.println("Este es el Programador");
        Personaje programador = new Programador();
        programador.trabajar();
    }

}