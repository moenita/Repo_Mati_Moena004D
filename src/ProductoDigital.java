public class ProductoDigital extends Producto{
    private int descuento;
    private String plataforma;

    ProductoDigital(String nombre, int precioBase, int stock, int descuento, String plataforma){
        super(nombre, precioBase, stock);
        this.descuento = descuento;
        this.plataforma = plataforma;
    }

    int getDescuento(){
        return this.descuento;
    }

    String getPlataforma(){
        return this.plataforma;
    }

    @Override
    public int calcularPrecioFinal() {
        return (getPrecioBase() * getDescuento()) / getDescuento();
    }

    @Override
    String mostrarInfo() {
        return super.mostrarInfo() + " Plataforma: " + getPlataforma() + " Descuento: " + getDescuento();
    }
}
