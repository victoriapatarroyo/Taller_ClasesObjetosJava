package tallerCafeteria;

import java.util.ArrayList;

public class Cafeteria {
    String nombreCafeteria;
    ArrayList<Pedido> listaPedidos;

    Cafeteria(String nombreCafeteria) {
        this.nombreCafeteria = nombreCafeteria;
        this.listaPedidos = new ArrayList<>();
    }

    public void agregarPedido(Pedido pedido) {
        listaPedidos.add(pedido);
    }

    public void mostrarPedidos() {
        System.out.println("Información pedidos");
        System.out.println(listaPedidos);
    }

    public void calcularVentasTotales() {
        double ventasTotales = 0;
        for(Pedido pedido : listaPedidos) {
            if(pedido.entregado) {
                ventasTotales = ventasTotales + pedido.calcularTotalPedido();
            }
        }
        System.out.println("\n--------------------------------------");
        System.out.println("Información ventas totales");
        System.out.println("Las ventas totales son de $" + ventasTotales);
    }
}
