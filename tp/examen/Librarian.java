package tp.examen;

import java.util.ArrayList;
import java.util.List;
/**
 * Esta clase representa un bibliotecario en el sistema.
 */
public class Librarian extends Person{
    private String department;
    private List<Book> books;

    /**
     * Constructor de la clase Librarian.
     * @param department Departamento del bibliotecario.
     * @param books Lista de libros.
     */
    public Librarian(String name, int id, String department, Book[] initiaBooks){
        super(name, id);
        this.department = department;
        this.books = new ArrayList<>();
        if (initiaBooks != null){
            for (Book book : initiaBooks){
                this.books.add(book);
            }
        }
    }

    /**
     * Metodo getter para obtener un departamento.
     * @return devuelve el departamento del bibliotecario.
     */
    public String getDepartment(){
        return department;
    }

    /**
     * M isMember.
     * @param id identificador del lubro.
     * @return devuelve si esta o no.
     */
    public boolean isMember(int id){    //metodo isMember que se le pasa por parametro un identificador.
        for (Book book : books){    //recorremos el grupo de libros
            if (book.getId() == id){    //si esta el id del libro que queremos (el id del libro coincide con el id)
                return true;    //devuelve verdadero
            }
        }
        return false;   //si no esta devuelve falso
    }

    /**
     * M add.
     * @param book libro a añadir.
     * @return si falso si el libro esta, si no se añade y devuelve v.
     */
    public boolean add(Book book){  //metodo add que se le pasa por parametro un libro
        if (!(isMember(book.getId()))){     //si el id del libro no esta en miembros
            books.add(book);    //se añade a la lista books el book(libro) que no esta en el grupo
            return true;    //devuelve verdadero si se ha añadido bien
        }
        return false;   //si esta devuelve falso.
    }

    /**
     * M remove.
     * @param id 
     * @return devuelve verdadero y lo elimina si esta.
     */
    public boolean remove(int id){  //metodo remove que se le pasa un id
        for (Book book : books){    //recorremos en la lista books el libro(book)
            if (book.getId() == id){    //si el id del libro es igual al id
                books.remove(book); //elimina de la lista books el libro
                return true;    //devuelve true si se ha eliminado bien
            }
        }
        return false;   //return false si el libro no esta
    }

    /**
     * M get.
     * @return 
     */
    public List<Book> getBooks(){   //metodo getBooks devuelve una lista de libros QUE GESTIONA EL BIBLIOTECARIO
        List<Book> sortedBooks = new ArrayList<>(books);    //creamos una nueva lista con nombre (sort = orden)
        sortedBooks.sort((b1, b2) -> Integer.compare(b1.getId(), b2.getId()));  //funcion lambda ordenada (se ordenan los libros por los id que hicimos en la clase Book)
        return sortedBooks; //devuelve la lista ordenada
    }

    /**
     * M getStatus()
     */
    @Override
    public void getStatus(){    //metodo getStatus() no devuelve nada solo imprime
        System.out.println("Lista de libros del bibliotecario " + getName() + ": ");
        for (Book book : getBooks()){   //recorremos de la lista de libros QUE GESTIONA EL BIBLIOTECARIO (getBooks()) y buscamos book
            System.out.println(book.toString()); //imprimimos los datos del book
        }
    }
}