package tallerCine;

public class Pelicula {
    String titulo;
    String genero;
    int duracion;
    int cantidadEntradas;

    Pelicula(String titulo, String genero, int duracion, int cantidadEntradas) {
        this.titulo = titulo;
        this.genero = genero;
        this.duracion = duracion;
        this.cantidadEntradas = cantidadEntradas;
    }

    public void venderEntrada() {
        if(cantidadEntradas == 0) {
            System.out.println("No hay entradas disponibles para la pelicula");
        } else {
            this.cantidadEntradas--;
        }
    }

    public void mostrarInformacionPelicula() {
        System.out.println("\n---------------------------");
        System.out.println("Titulo: " + titulo);
        System.out.println("Género: " + genero);
        System.out.println("Duración: " + duracion);
        System.out.println("Cantidad entradas disponibles: " + cantidadEntradas);
    }
}
