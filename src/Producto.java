public abstract class Producto {
    private String nombre;
    private int precioBase;
    private int stock;

    Producto(String nombre, int precioBase, int stock){
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.stock = stock;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPrecioBase() {
        return precioBase;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public abstract calcularPrecioFinal();

    public String mostrarInfo(){
        return "Juego: " + this.nombre + " El precio es: " + this.precioBase + " El stock disponible es: " + this.stock;
    }
}

