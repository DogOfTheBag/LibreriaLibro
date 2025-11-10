import java.util.ArrayList;

public class Libreria {
    private String nombre;
    private String ciudad;
    private ArrayList<Libro> libros;

    public Libreria(String nombre, String ciudad, ArrayList<Libro> libros) {
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.libros = libros;
    }

    public Libreria() {
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public ArrayList<Libro> getLibros() {
        return libros;
    }

    public void setLibros(ArrayList<Libro> libros) {
        this.libros = libros;
    }

    @Override
    public String toString() {
        return "Libreria{" +
                "nombre='" + nombre + '\'' +
                ", ciudad='" + ciudad + '\'' +
                ", libros=" + libros +
                '}';
    }
}
