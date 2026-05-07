package controller;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import model.Libro;
import model.Prestamo;
import model.Socio;

import java.util.ArrayList;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Biblioteca {
    private String nombre;
    private ArrayList<Prestamo> prestamos;
    private Libro libros;
    private int recaudacion;


    public void registrarPrestamo(Prestamo p){
      for (Prestamo prestamo:prestamos){
          if (!p.isActivo()){
              prestamos.add(prestamo);
          }
      }

    }
    //finalizar prestamo:

    public void finalizarPrestamo(String dni){
        for (Prestamo prestamo:prestamos){
            if (!prestamo.isActivo() && prestamo.getSocio().getDni().equals(prestamo.getDiasRetraso())){
                return;
            }else {
                setRecaudacion(10);
            }
        }
        System.out.println("RECIBO");
        for (Prestamo p:prestamos){
            System.out.println("Datos del socio: ");
            p.getSocio().mostrarDatos();
            System.out.println("Datos del libro: ");
            libros.mostrarDatos();
        }

    }

    //listar prestamos:
    public void listarPrestamos(Prestamo prestamo){
        System.out.println("Datos de prestamo: ");
       for (Prestamo p1 : prestamos){
           p1.mostarDatos();
       }
    }
    //prestamos activos
    public void prestamosActivos(Prestamo prestamo){
        for (Prestamo prestamo1:prestamos){
            if (!prestamo1.isActivo()){
                prestamo1.mostarDatos();
            }
        }
    }



}
