package model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Coche {
    private String tipoGasolina;
    private int litrosDeposito;

//ponerGasolina

    public void ponerGasolina(){}

}
