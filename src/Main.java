import biblioteca.Autor;
import biblioteca.Libro;
import biblioteca.LibrosxUsuarios;
import biblioteca.Usuario;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Autor> autores = new ArrayList();
        Autor autor = new Autor("MONO", "Hola");

        Autor mono=new Autor("MONoter", "antartika");
        Autor Alejo=new Autor("MONAlejo", "Portugal");
        Libro librito=new Libro(3, "Mivida en las calles del bronx", "Biografia", 2028, true, mono);
        Libro memories=new Libro(4, "Alejooo", "Historia", 2028, true, Alejo);
        Libro libro = new Libro(1, "Hola", "que mas", 2025, false, autor);
        Libro libro2 = new Libro(2, "Holaa", "que mas hola", 2025, false, autor);
        autores.add(autor);
        autores.add(mono);
        autores.add(Alejo);
        //Ordenar el autor por cantidad de libros
        //De mas a menos libros
        ArrayList<Libro> libros= new ArrayList();
        libros.add(librito);
        libros.add(libro2);
        libros.add(memories);
        System.out.println(memories.isDisponible());
        libros.add(libro);
        Usuario jp=new Usuario(1, "moneco", "gfgrg", "344445");
        LibrosxUsuarios w=new LibrosxUsuarios(1, "25/03/2025", memories, jp);
        System.out.println(memories.isDisponible());
      //Crear un menu para jean paul
      //Muestre los libros disponibles
      //Muestre los autores y sus libros
      //Pueden prestar libros
      //Mostrar el historial de los prestamos de los libros
      //Mostrar los prestamos realizados por JP
    }
}
