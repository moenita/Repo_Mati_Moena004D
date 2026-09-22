public class ProductoFisico extends Producto {
    private int costoEnvio;

    ProductoFisico(String nombre, int precioBase, int stock, int costoEnvio){
        super(nombre, precioBase, stock);
        this.costoEnvio = costoEnvio;
    }

    int getCostoEnvio(){
        return this.costoEnvio;
    }

    @Override
    public int calcularPrecioFinal() {
        return getPrecioBase() + getCostoEnvio();
    }

    @Override
    String mostrarInfo() {
        return super.mostrarInfo() + "Tu costo de envio es de: " + getCostoEnvio();
    }
}
