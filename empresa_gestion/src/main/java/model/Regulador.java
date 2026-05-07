package model;

public interface Regulador {
    //metodos -> abs public
    //metodos -> default
    default void metodoComun(){
        System.out.println("Este metodo lo tendran los requeladores");
    }

    //como se le sube el salario de un tranbajador
    boolean subirSalario(Trabajador trabajador, int salario);

    // variables -> const static
    String regulador = "REGULADOR OFICIAL";

}