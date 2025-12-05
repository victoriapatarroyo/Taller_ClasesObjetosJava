package tallerCafeteria;

public class Pedido {
    int idPedido;
    Producto producto;
    int cantidadComprada;
    boolean entregado;

    Pedido(int idPedido, Producto producto, int cantidadComprada) {
        this.idPedido = idPedido;
        this.producto = producto;
        this.cantidadComprada = cantidadComprada;
        this.entregado = false;
    }

    public void entregarPedido() {
        this.entregado = true;
        int i = 0;

        while(i < cantidadComprada) {
            producto.marcarVentaProducto();
            i++;
        }
    }

    public double calcularTotalPedido() {
        double totalPedido = 0;
        totalPedido = cantidadComprada * producto.precioProducto;
        return totalPedido;
    }

    public void mostrarDetallePedido() {
        System.out.println("\n-----------------------------");
        System.out.println("Detalle del pedido");
        System.out.println("Número pedido: "+ idPedido);
        System.out.println("Producto: " + producto.nombreProducto);
        System.out.println("Precio unitario: " + producto.precioProducto);
        System.out.println("Cantidad pedida: " + cantidadComprada);
        System.out.println("Precio pedido: " + (cantidadComprada * producto.precioProducto));
        System.out.println("Pedido entregado: " + entregado);
    }
}
