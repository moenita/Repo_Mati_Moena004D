public abstract class Producto {
    private String nombre;
    private int precioBase;
    private int stock;

    Producto(String nombre, int precioBase, int stock){
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.stock = stock;
    }

    String getNombre(){
        return this.nombre;
    }

    int getPrecioBase(){
        return this.precioBase;
    }

    int getStock(){
        return this.stock;
    }

    public void setStock(int stock){
        if (stock < 0) {
            System.out.println("No puedes poner un stock negativo");
        }
        else {
            System.out.println("Stock actualizado con exito!");
            this.stock = stock;
        }
    }

    public abstract int calcularPrecioFinal();

    String mostrarInfo(){
        return this.getNombre() + " $" + this.getPrecioBase() + "Stock: " + this.stock;
    }
}
