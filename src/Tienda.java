import java.util.Scanner;
import java.util.ArrayList;

public class Tienda {

    static ArrayList<ProductoDigital> coleccion_juegos_digitales = new ArrayList<>();
    static ArrayList<ProductoFisico> coleccion_juegos_fisicos = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        mostrarMenu();
    }

    static void mostrarMenu(){
        boolean menuActivo = true;
        System.out.println("Bienvenido a la tiendita de la 4D de HachiMaki!");
        
        try {
            while (menuActivo) {
                System.out.println("=== MENU ===");
                System.out.println("1.- Registrar productos");
                System.out.println("2.- Listar inventario");
                System.out.println("3.- Buscar producto por nombre");
                System.out.println("4.- Vender producto");
                System.out.println("5.- Resumen del inventario");
                System.out.println("6.- Salir");
                System.out.println("7.- Opcion secreta... solo dev's");

                System.out.println("Selecciona una opcion: ");

                String opcion_usuario = scanner.nextLine();

                switch (opcion_usuario) {
                    case "1":
                        registrarProducto();
                        break;

                    case "2":

                        break;

                    case "3":

                        break;

                    case "4":

                        break;

                    case "5":

                        break;

                    case "6":

                        break;

                    case "7":

                        break;
                
                    default:
                        break;
                }
            }
            
        } catch (Exception e) {
            System.out.println("Ocurrio un error en el menu!" + e.getMessage());
        }
    }


    static void registrarProducto(){
        boolean mostrar_menu = true;
        
        while (mostrar_menu) {
            System.out.println("Seleccione el tipo de juego que desea registrar: ");
            System.out.println("1.- Juego Fisico");
            System.out.println("2.- Juego Digital");
            System.out.println("3.- Salir");
        
            String tipo_juego_seleccionado = scanner.nextLine();

            switch (tipo_juego_seleccionado) {
                case "1":
                    registrarJuegoFisico();
                    mostrar_menu = false;
                    break;
                case "2":
                    registrarJuegoDigital();
                    mostrar_menu = false;
                    break;
                case "3":
                    mostrar_menu = false;
        
                default:
                    break;
            }
        }
    }

    static void registrarJuegoFisico(){
        System.out.println("Nombre: ");
        String nombre = scanner.nextLine();

        try {
            System.out.println("Precio base: ");
            int precioBase = Integer.parseInt(scanner.nextLine());
            

            System.out.println("Stock: ");
            int stock = Integer.parseInt(scanner.nextLine());

            System.out.println("Costo envio: ");
            int costoEnvio = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Error, ingrese numero enteros positivos!");
        }

    }

    static void registrarJuegoDigital(){
        System.out.println("Nombre: ");
        String nombre = scanner.nextLine();

        try {
            System.out.println("Precio base: ");
            int precioBase = Integer.parseInt(scanner.nextLine());
            

            System.out.println("Stock: ");
            int stock = Integer.parseInt(scanner.nextLine());

            System.out.println("Descuento: ");
            int descuento = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Error, ingrese numero enteros positivos!");
        }

        System.out.println("Plataforma: ");
        String plataforma = scanner.nextLine();
    }
}
