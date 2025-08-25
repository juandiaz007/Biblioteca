package biblioteca;

public class LibrosxUsuarios {//Se puede llamar prestamos
    private long codigo;
    private String date;
    private Libro libro;
    private Usuario usuario;
    public LibrosxUsuarios() {}

    public LibrosxUsuarios(long codigo, String date, Libro libro, Usuario usuario) {
        this.codigo = codigo;
        this.date = date;
        this.libro = libro;
        this.usuario = usuario;
        this.libro.prestamo.add(this);
        this.libro.setDisponible(false);
        this.usuario.prestamos.add(this);
    }
}
