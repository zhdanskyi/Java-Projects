import controller.Tienda;
import model.Almacen;
import model.Bicicleta;
import model.Tipo;

public class Main {
    public static void main(String[] args) {
        Tienda  tienda = new Tienda(100);
        Almacen almacen = new Almacen(4);



        Bicicleta bicicleta1 = new Bicicleta(27,29,4.5,800,"L",true, Tipo.MTB);
        Bicicleta bicicleta2 = new Bicicleta(2,27,4.5,100,"M",true, Tipo.PASEO);
        Bicicleta bicicleta3 = new Bicicleta(8,24,4.5,200,"S",true, Tipo.CARRETERA);
        Bicicleta biciclet4 = new Bicicleta(4,27,4.5,200,"L",false, Tipo.PASEO);
        Bicicleta biciclet5 = new Bicicleta(6,27,4.5,200,"L",false, Tipo.CARRETERA);

        tienda.agregarBici(bicicleta1);
        tienda.agregarBici(bicicleta2);
        tienda.agregarBici(bicicleta3);
        tienda.agregarBici(biciclet4);
        tienda.agregarBici(biciclet5);


        bicicleta1.mostrarDatos();
        bicicleta2.mostrarDatos();
        bicicleta3.mostrarDatos();
        biciclet4.mostrarDatos();
        biciclet5.mostrarDatos();

        almacen.biciReparada(bicicleta1);
        almacen.biciReparada(bicicleta2);
        almacen.biciReparada(bicicleta3);














    }
}
