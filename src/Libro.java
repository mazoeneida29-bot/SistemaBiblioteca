public class Libro {
    private String NombreLibro;
    private String autor;
    private boolean disponible;

    public Libro (String NombreLibro, String autor) {
        this.NombreLibro = NombreLibro;
        this.autor=autor;
        this.disponible=true;

    }

    public String getNombreLibro() {
        return NombreLibro;}

    public boolean isDisponible() {
        return disponible; }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

}
