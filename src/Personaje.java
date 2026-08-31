public class Personaje {
    //Se declara la variable, más no se inicializa
    private String nombre;
    String apellido;
    private int vida;
    //En este caso si se declara
    boolean esta_vivo = true;
    private int edad;

    public void setNombre(String nombre){
        nombre.toUpperCase();

        switch (nombre) {
            case "WEON":
                this.nombre = "****";
                break;
            
            case "TONTO":
                this.nombre = "*****";

            case "NIGGA":
                this.nombre = "*****";    
            default:
                this.nombre = nombre;
                break;
        }
        this.nombre = nombre;
    }

    public String mostrarNombre(){
        return this.nombre;
    }

    public void ingresarEdad(int vida){
        if (edad < 0){
            System.out.println("La edad ingresada es menor que 0, se te ha asignado la eda default.");
            this.edad = 18;
        }
        else{
            this.edad = vida;
        }
    }
    public int verEdad(){
        return this.edad;
    }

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

    public void trabajar(){
        System.out.println("Chambeando en...");
    }

}
