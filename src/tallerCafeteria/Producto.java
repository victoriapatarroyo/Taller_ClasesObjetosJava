package tallerCafeteria;

public class Producto {
    String nombreProducto;
    double precioProducto;
    int cantidadVendida;

    Producto(String nombreProducto, double precioProducto) {
        this.nombreProducto = nombreProducto;
        this.precioProducto = precioProducto;
        this.cantidadVendida = 0;
    }

    public void marcarVentaProducto() {
        this.cantidadVendida++;
    }

    public void mostrarInformacionProducto() {
        System.out.println("\n------------------------------");
        System.out.println("Información producto");
        System.out.println("Nombre: " + nombreProducto);
        System.out.println("Precio: $" + precioProducto);
        System.out.println("Cantidad vendida: " + cantidadVendida);
    }
}
