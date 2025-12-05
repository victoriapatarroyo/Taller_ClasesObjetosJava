package tallerCine;

public class Reserva {
    Pelicula pelicula;
    Sala sala;
    String nombreCliente;

    Reserva(Pelicula pelicula, Sala sala, String nombreCliente) {
        this.pelicula = pelicula;
        this.sala = sala;
        this.nombreCliente = nombreCliente;
    }

    public void procesarReserva() {
        pelicula.venderEntrada();
        sala.ocuparAsiento();

        System.out.println("\n--------------------------------");
        System.out.println("La reserva ha sido procesada");
    }

    public void mostrarInformacionReserva() {
        System.out.println("\n--------------------------------");
        System.out.println("Información reserva");
        System.out.println("Cliente: " + nombreCliente);
        pelicula.mostrarInformacionPelicula();
        sala.mostrarEstadoSala();
    }
}
