class Usuario extends Persona {
    private int librosPrestados;
    public Usuario (String nombre, String numeroDocumento) {
        super(nombre, numeroDocumento);
        this.librosPrestados = 0;
    }
    public void incrementarLibros ()
    {this.librosPrestados++; }
    public int getLibrosPrestados (){
        return librosPrestados;}


}
