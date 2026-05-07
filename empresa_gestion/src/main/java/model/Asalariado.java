package model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;

@NoArgsConstructor
@Data
@EqualsAndHashCode(callSuper = true) // Importante para que Lombok considere nombre, dni, etc.
public final class Asalariado extends Trabajador {

    private int nPagas;
    private int irpf;
    private double salarioNetoAnual; // Cambiado a double para mayor precisión

    public Asalariado(String nombre, String apellido, String dni, int sueldo, int nPagas, int irpf) {
        super(nombre, apellido, dni, sueldo);
        this.nPagas = nPagas;
        this.irpf = irpf;
        // Corrección del cálculo: usamos 100.0 para forzar decimales
        this.salarioNetoAnual = sueldo - (sueldo * (irpf / 100.0));
    }

    @Override
    public void calcularNeto() {
        // Calculamos el neto mensual basado en el neto anual y las pagas
        double netoMes = salarioNetoAnual / nPagas;
        System.out.printf("Salario Neto Mensual (%d pagas): %.2f€%n", nPagas, netoMes);
    }

    @Override
    public void calcularBruto() {
        // El bruto anual está en la clase padre (sueldo)
        double brutoMes = (double) getSueldo() / nPagas;
        System.out.printf("Salario Bruto Mensual: %.2f€%n", brutoMes);
    }

    @Override
    public boolean subriSalario(Trabajador trabajador, int incremento) {
        return false;
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Número de pagas: " + nPagas);
        System.out.println("Retención IRPF: " + irpf + "%");
        System.out.printf("Salario Neto Anual: %.2f€%n", salarioNetoAnual);
    }
}