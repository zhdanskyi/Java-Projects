import java.util.spi.LocaleServiceProvider;

public class Main{
    public static void main(String[] args) {
     ClaseA a = new ClaseA("Clase A", 1);
     //tiene que ser estatica la clase para poder cogerla de la clase A;
        // senesecita calse A porque lA B esta dentro de la A;
        ClaseA.ClaseB b = a.new ClaseB("Clase B",5);

        a.mostrarDatos();
        b.mostrarDatosClaseB();




    }
}