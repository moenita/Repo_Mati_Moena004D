public class Publicacion {
    private String id;
    private String autor;
    private String fecha_creacion;
    private int likes;
    protected boolean esta_activa = true;
    

    Publicacion(String id, String autor){
        this.id = id;
        this.autor = autor;
        this.likes = 0;
    }

    void setAutor(String nombre){
        if (nombre.length() > 20){
            System.out.println("El nombre debe ser menor a 20 caracteres");
        }
        else {
            this.autor = nombre;
        }
    }

    public void darLike(){
        this.likes = this.likes + 1;
    }

    public int getLike(){
        return this.likes;
    }
}
