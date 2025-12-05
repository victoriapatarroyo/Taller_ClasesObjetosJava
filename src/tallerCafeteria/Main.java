package tallerCafeteria;

public class Main {
    public static void main(String[] args) {
        //Instanciamiento de objetos Producto
        Producto arepa = new Producto("Arepa", 2000.0);
        Producto jugoNaranja = new Producto("Jugo naranja", 3000.0);
        Producto cafeTinto = new Producto("Café tinto", 1500.0);

        //Instanciamiento de objetos Pedido
        Pedido pedidoArepa1 = new Pedido(1, arepa, 2);
        Pedido pedidoJugoNaranja = new Pedido(2, jugoNaranja, 3);
        Pedido pedidoArepa2 = new Pedido(3, arepa, 5);
        Pedido pedidoCafe1 = new Pedido(4, cafeTinto, 2);
        Pedido pedidoCafe2 = new Pedido(4, cafeTinto, 7);

        //Instanciamiento de objeto Cafeteria
        Cafeteria miCafeteria = new Cafeteria("Cafetería de Vicky");
        miCafeteria.agregarPedido(pedidoArepa1);
        miCafeteria.agregarPedido(pedidoJugoNaranja);
        miCafeteria.agregarPedido(pedidoArepa2);
        miCafeteria.agregarPedido(pedidoCafe1);
        miCafeteria.agregarPedido(pedidoCafe2);

        //Entrega de pedido
        pedidoArepa1.entregarPedido();
        pedidoArepa2.entregarPedido();
        pedidoCafe2.entregarPedido();

        //Visualización del detalle del pedido
        pedidoArepa1.mostrarDetallePedido();
        pedidoJugoNaranja.mostrarDetallePedido();
        pedidoArepa2.mostrarDetallePedido();
        pedidoCafe1.mostrarDetallePedido();
        pedidoCafe2.mostrarDetallePedido();

        //Visualizar cálculo de las ventas totales
        miCafeteria.calcularVentasTotales();

        //Visualización de las cantidades vendidas por producto entregado
        System.out.println("\n-------------------------");
        System.out.println("Cantidades vendidas por producto");
        System.out.println(arepa.nombreProducto + ": " + arepa.cantidadVendida);
        System.out.println(jugoNaranja.nombreProducto + ": " + jugoNaranja.cantidadVendida);
        System.out.println(cafeTinto.nombreProducto + ": " + cafeTinto.cantidadVendida);
    }
}
