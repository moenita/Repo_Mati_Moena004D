public class Hacker extends Personaje {
    int inteligencia;

    @Override
    public void trabajar(){
        super.trabajar(); //sobreescribe el metodo pero conserva el metodo original, imprime ambos.
        System.out.println("Buscando vulnerabilidades...");
    }
}
