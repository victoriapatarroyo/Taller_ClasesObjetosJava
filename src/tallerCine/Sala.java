package tallerCine;

public class Sala {
    String identificador;
    String tipoSala;
    int capacidadTotal;
    int asientosOcupados;

    Sala(String identificador, String tipoSala, int capacidadTotal, int asientosOcupados) {
        this.identificador = identificador;
        this.tipoSala = tipoSala;
        this.capacidadTotal = capacidadTotal;
        this.asientosOcupados = asientosOcupados;
    }

    public void ocuparAsiento() {
        this.asientosOcupados++;
    }

    public void mostrarEstadoSala() {
        System.out.println("\n-------------------------------");
        System.out.println("Sala: " + identificador);
        System.out.println("Tipo sala: " + tipoSala);
        System.out.println("Capacidad: " + capacidadTotal);
        System.out.println("Asientos reservados: " + asientosOcupados);
    }
}
