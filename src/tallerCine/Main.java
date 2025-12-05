package tallerCine;

public class Main {
    public static void main(String[] args) {
        Pelicula pelicula = new Pelicula("Frankesntain", "Drama", 120, 50);
        Sala sala = new Sala("1", "IMAX", 50, 0 );

        Pelicula pelicula2 = new Pelicula("Zootopia 2", "Infantil", 100, 40);
        Sala sala2 = new Sala("2", "3D", 30, 3);

        Reserva reserva1 = new Reserva(pelicula, sala, "Victoria Patarroyo");
        reserva1.procesarReserva();
        pelicula.mostrarInformacionPelicula();
        sala.mostrarEstadoSala();
        reserva1.mostrarInformacionReserva();

        Reserva reserva2 = new Reserva(pelicula, sala, "Jorge Suárez");
        reserva2.procesarReserva();
        pelicula.mostrarInformacionPelicula();
        sala.mostrarEstadoSala();
        reserva2.mostrarInformacionReserva();

        Reserva reserva3 = new Reserva(pelicula, sala, "Francisco López");
        reserva3.procesarReserva();
        pelicula.mostrarInformacionPelicula();
        sala.mostrarEstadoSala();
        reserva3.mostrarInformacionReserva();

        Reserva reserva4 = new Reserva(pelicula2, sala2, "Rocío Díaz");
        reserva4.procesarReserva();
        pelicula2.mostrarInformacionPelicula();
        sala2.mostrarEstadoSala();
        reserva4.mostrarInformacionReserva();

        Reserva reserva5 = new Reserva(pelicula2, sala2, "Luciana Ruíz");
        reserva5.procesarReserva();
        pelicula2.mostrarInformacionPelicula();
        sala2.mostrarEstadoSala();
        reserva5.mostrarInformacionReserva();
    }
}
