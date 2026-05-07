package model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
@EqualsAndHashCode(callSuper = true)
public class Autonomo extends Trabajador {

    private int segurosSociales; // Cuota mensual de autónomos
    private boolean ayuda;

    public Autonomo(String nombre, String apellido, String dni, int sueldo, int segurosSociales) {
        super(nombre, apellido, dni, sueldo);
        this.segurosSociales = segurosSociales;
        this.ayuda = false;
    }

    @Override
    public void calcularNeto() {
        // Sueldo anual / 12 meses - cuota mensual
        double netoMes = (getSueldo() / 12.0) - segurosSociales;
        System.out.printf("Sueldo Neto Mensual (Autónomo): %.2f€ (Cuota SS: %d€)%n", netoMes, segurosSociales);
    }

    @Override
    public void calcularBruto() {
        double brutoMes = getSueldo() / 12.0;
        System.out.printf("Sueldo Bruto Mensual (Autónomo): %.2f€%n", brutoMes);
    }

    @Override
    public boolean subriSalario(Trabajador trabajador, int incremento) {
        return false;
    }

    public void pedirAyuda() {
        if (!ayuda) {
            // Reducimos los seguros sociales a la mitad
            this.segurosSociales = this.segurosSociales / 2;
            this.ayuda = true;
            System.out.println("Ayuda concedida. Nueva cuota de Seguros Sociales: " + segurosSociales + "€");
        } else {
            System.out.println("El autónomo con DNI " + getDni() + " ya está disfrutando de la ayuda.");
        }
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Seguros Sociales (cuota): " + segurosSociales + "€");
        System.out.println("¿Tiene ayuda aplicada?: " + (ayuda ? "Sí" : "No"));
    }
}