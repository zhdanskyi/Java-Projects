package model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Prestamo {
    private  Socio socio;
    private Libro libros;
    private int diasPrestamo;
    private int diasRetraso;
    private boolean activo;



   public int calcularMulta(int precioPorDiaRetraso){
       if (diasRetraso==0){
            precioPorDiaRetraso = 0 ;
       }else {
           if (diasRetraso>=10){
               return (int) (precioPorDiaRetraso = (int)(Math.random()+6*(10)));
           }else if (diasRetraso>=20){
              return precioPorDiaRetraso = (int)(Math.random()+11*(20));
           }

       }
        return precioPorDiaRetraso;
   }

    //mostar datos:
    public void mostarDatos(){
       socio.mostrarDatos();
        System.out.println("Libros:");
        libros.mostrarDatos();

        System.out.println("Dias Prestamo = " + diasPrestamo);
        System.out.println("Dias Retraso = " + diasRetraso);
        System.out.println("activo = " + activo);

    }

}


