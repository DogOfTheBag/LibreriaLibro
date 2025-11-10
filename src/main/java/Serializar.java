import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class Serializar {
    public static void main(String[] args) throws IOException {
       /*Este ejercicio trata de guardar la info que tengamos en un programa a un XML y un json*/

        //creamos libros y libreria, lo metes en el arraylist...
        Libro libro1 = new Libro("Drácula","Bram Stocker","978-8420674161","Alianza" );
        Libro libro2 = new Libro("1984","George Orwell", "978-8499890944","Círculo");

        ArrayList<Libro> libros = new ArrayList<>();
        libros.add(libro1);
        libros.add(libro2);

        Libreria libreria = new Libreria("LectuLandia", "Guadalajara",libros);

        /*Aquí nos pondremos ya a guardar la información a los ficheros
        * es igual guardar en json y XML, simplemente una es con objectMapper y la otra con xmlMapper*/

        ObjectMapper jsonMapper = new ObjectMapper();
        jsonMapper.writerWithDefaultPrettyPrinter().writeValue(new File("libreria.json"), libreria);

        XmlMapper xmlMapper = new XmlMapper();
        xmlMapper.writerWithDefaultPrettyPrinter().writeValue(new File("libreria.xml"), libreria);

        System.out.println("Datos guardados en los ficheros correspondientes");

    }
}
