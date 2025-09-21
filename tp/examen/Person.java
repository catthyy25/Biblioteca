package tp.examen;

import java.util.*;

/**
 * Esta clase representa una persona en el sistema.
 */
public abstract class Person{
    private String name;
    private int id;

    /**
     * Constructor de la clase Person.
     * @param name Nombre de la persona.
     * @param id Identificador de la persona.
     */
    public Person(String name, int id){
        this.name = name;
        this.id = id;
    }

    /**
     * Método que devuelve el identificador.
     * @return Devuelve el identificador.
     */
    public int getId(){
        return this.id;
    }

    /**
     * Método que devuelve el nombre de la persona.
     * @return Devuelve el nombre de la persona.
     */
    public String getName(){
        return this.name;
    }

    /**
     * Método abstracto que imprime por pantalla y no devuelve nada.
     */
    public abstract void getStatus();

    /**
     * Método equals() y hashCode().
     */
    @Override
    public boolean equals(Object obj){
        if (this == obj) return true;
        if (this == null) return false;
        if (!(obj instanceof Person)) return false;

        Person other = (Person) obj;
        return this.id == other.id && Objects.equals(this.name, other.name);
    }

    @Override
    public int hashCode(){
        return Objects.hash(id, name);
    }

}