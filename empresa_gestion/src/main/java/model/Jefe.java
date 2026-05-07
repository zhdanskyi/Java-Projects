package model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
@EqualsAndHashCode(callSuper = true)
public class Jefe extends Trabajador {

    private int nivelResponsabilidad;

    public Jefe(String nombre, String apellido, String dni, int sueldo, int nivelResponsabilidad) {
        super(nombre, apellido, dni, sueldo);
        this.nivelResponsabilidad = nivelResponsabilidad;
    }

    @Override
    public void calcularNeto() {
        // Forzamos división decimal con 12.0
        double netoMes = getSueldo() / 12.0;
        System.out.printf("Salario Neto Mensual (Jefe): %.2f€%n", netoMes);
    }

    @Override
    public void calcularBruto() {
        // En tu lógica el bruto y neto coinciden para el Jefe,
        // pero podrías añadirle un bono por responsabilidad aquí.
        double brutoMes = getSueldo() / 12.0;
        System.out.printf("Salario Bruto Mensual (Jefe): %.2f€%n", brutoMes);
    }

    @Override
    public boolean subriSalario(Trabajador trabajador, int incremento) {
        return false;
    }

    public void cambiarResponsabilidad(int nivel) {
        if (nivel < 0) {
            System.out.println("Error: El nivel de responsabilidad no puede ser negativo.");
        } else if (nivel > 5) {
            System.out.println("Error: El nivel máximo permitido es 5.");
        } else if (this.nivelResponsabilidad == nivel) {
            System.out.println("Aviso: El jefe ya tiene el nivel " + nivel);
        } else {
            this.nivelResponsabilidad = nivel;
            System.out.println("Nivel de responsabilidad actualizado a: " + nivel);
        }
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Nivel de Responsabilidad: " + nivelResponsabilidad);
    }

    public boolean contratarTrabajador(Trabajador trabajador) {
        // Simplificación de la lógica:
        if (trabajador instanceof Asalariado) {
            // Solo contrata asalariados si cobran 30k o menos
            return trabajador.getSueldo() <= 30000;
        }

        if (trabajador instanceof Autonomo) {
            // Solo contrata autónomos si cobran menos de 30k
            return trabajador.getSueldo() < 30000;
        }

        // No tiene permiso para contratar otros tipos (como otros Jefes o Directivos)
        return false;
    }
}