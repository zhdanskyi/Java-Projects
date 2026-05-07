package model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Coche {

    private String marca;
    private String modelo;
    private String matricula;
    private int cv;
    private int km;      // km recorridos
    private int puntos;  // puntos acumulados

    public void acelerar(int incremento){
        km += incremento; // avanza según incremento
    }

    public void sumarPuntos(int p){
        puntos += p;
    }

    public void mostrarDatos(){
        System.out.println(marca + " " + modelo + " (" + matricula + ") - CV: " + cv + " - Km: " + km + " - Puntos: " + puntos);
    }

    @Override
    public String toString(){
        return marca + " " + modelo + " (" + matricula + ") - Km: " + km + " - Puntos: " + puntos;
    }
}
