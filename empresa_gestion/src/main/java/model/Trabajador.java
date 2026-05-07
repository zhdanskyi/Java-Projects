package model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

@NoArgsConstructor
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public abstract class Trabajador extends Persona {

    private int sueldo; // Sueldo bruto anual base

    public Trabajador(String nombre, String apellido, String dni, int sueldo) {
        super(nombre, apellido, dni);
        this.sueldo = sueldo;
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Sueldo Base: " + sueldo + "€");
    }

    // Métodos abstractos que implementarán las clases hijas
    public abstract void calcularNeto();
    public abstract void calcularBruto();

    public abstract boolean subriSalario(Trabajador trabajador, int incremento);
}