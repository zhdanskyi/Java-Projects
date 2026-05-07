import controller.Biblioteca;
import model.Libro;
import model.Prestamo;
import model.Socio;

import java.lang.foreign.MemorySegment;

public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        biblioteca.setNombre("Biblioteca");

        Socio socio1 = new Socio("Pablo","1234A",1234);
        Socio socio2 = new Socio("EScobar","1234b",2345);


        Libro libro1 = new Libro("Biologia","Marco Navarro",1234);
        Libro libro2 = new Libro("Ciencias","Paco Lucia",1234);
        Libro libro3 = new Libro("Historia","Franco Sanchez",1234);
        Libro libro4 = new Libro("Lengua","Joel Sanchez",1234);

        Prestamo prestamo1 = new Prestamo(socio1,libro2,4,3,false);
        Prestamo prestamo2 = new Prestamo(socio1,libro2,0,0,true);
        prestamo1.mostarDatos();
        biblioteca.finalizarPrestamo("1234A");





    }
}
