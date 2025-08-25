package biblioteca;

import java.util.ArrayList;

public class Libro {
    private long id;
    private String titulo;
    private String genero;
    private int año;
    private boolean disponible;
    private Autor autor;
    public ArrayList<LibrosxUsuarios> prestamo= new ArrayList();
    public Libro(long id, String titulo, String genero, int año, boolean disponible, Autor autor) {
        this.id = id;
        this.titulo = titulo;
        this.genero = genero;
        this.año = año;
        this.disponible = disponible;
        this.autor = autor;
        this.autor.addLibro(this);
    }
    public Libro() {}

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getAño() {
        return año;
    }

    public void setAño(int año) {
        this.año = año;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
    public Autor getAutor() {
        return this.autor;
    }
    public void setAutor(Autor autor) {
        this.autor = autor;
    }
}
