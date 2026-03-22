
public class Prestamo {
    public void registrarPrestramo (Usuario usuario, Libro libro) {
        if (libro.isDisponible()) {
            libro.setDisponible(false);
            usuario.incrementarLibros();
            System.out.println("Libro prestado a: " + usuario.getNombre() +"\nNombre del libro: " + libro.getNombreLibro());
        } else {
            System.out.println("El libro: " + libro.getNombreLibro() + "NO Esta disponible.");
        }
    }
}
