package model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Surtidor {
    private int capacidadTotal;
    private int capacidadActual;
    private String tipo;
    private boolean estadoFuncion;
    //arreglar
    //rellenar
    //quitarGasolina

}
