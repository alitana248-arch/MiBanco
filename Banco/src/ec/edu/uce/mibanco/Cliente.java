package ec.edu.uce.mibanco;

public class Cliente {

    // ATRIBUTOS
    private int id;
    private String nombre;
    private int edad;

    // CONSTRUCTOR VACÍO
    public Cliente() {

    }

    // GETTERS Y SETTERS

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
}
