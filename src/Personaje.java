public class Personaje {
    //Se declara la variable, más no se inicializa
    String nombre;
    String apellido;
    private int vida;
    //En este caso si se declara
    boolean esta_vivo = true;

    public void setearVida(int vida){
        if (vida < 0){
            this.vida = 0;
        }
        else{
            this.vida = vida;
        }
    }

    public int verVida(){
        return this.vida;
    }
}
