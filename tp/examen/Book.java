package tp.examen;

import java.util.Objects;

/**
 * Esta clase representa un libro en el sistema.
 */
public class Book implements Comparable<Book>{
    private String title;
    private int id;
    private String genre;

    /**
     * Contructor de la clase Libro.
     * @param title
     * @param id
     * @param genre
     */
    public Book(String title, int id, String genre){
        this.title = title;
        this.id = id;
        this.genre = genre;
    }

    /**
     * Método que devuelve el id del libro.
     * @return identificador del libro.
     */
    public int getId(){
        return this.id;
    }

    /**
     * Método que devuelve el título del libro.
     * @return nombre del libro.
     */
    public String getName(){
        return this.title;
    }

    /**
     * Método que devuelve el genero del libro.
     * @return género del libro.
     */
    public String getGenre(){
        return this.genre;
    }

    /**
     * Método toString que devuelve una ristra.
     * @return ristra.
     */
    @Override
    public String toString(){
        return this.title + ": " + this.genre;
    }

    /**
     * Método comparación de identificadores de dos libros.
     */
    @Override
    public int compareTo(Book other){
        return Integer.compare(this.id, other.id);
    }

    /**
     * Método equals() y hashCode().
     */
    @Override
    public boolean equals(Object obj){
        if (this == obj) return true;
        if (this == null) return false;
        if (!(obj instanceof Person)) return false;

        Person other = (Person) obj;
        return this.getId() == other.getId();
    }

    @Override
    public int hashCode(){
        return Objects.hash(id, title);
    }

}