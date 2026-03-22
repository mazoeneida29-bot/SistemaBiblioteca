public class Main {
    public static void main(String[] args) {

        Libro libro1 = new Libro("La divina comedia ", "Dante");
        Libro libro2 = new Libro("El principito ", "Antoine de Saint");

        Usuario usuario1 = new Usuario("Sofia", "1193097162");

        Prestamo prestamo = new Prestamo();

        prestamo.registrarPrestramo(usuario1, libro1);
        prestamo.registrarPrestramo(usuario1, libro1);
        prestamo.registrarPrestramo(usuario1, libro2);

        System.out.println("\nCantidad de libros prestados: " + usuario1.getLibrosPrestados());
    }
}