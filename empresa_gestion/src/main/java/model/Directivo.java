package model;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public final class Directivo extends Trabajador implements Regulador {

    private int beneficios;

    // El constructor debe incluir los datos del padre (Persona/Trabajador)
    public Directivo(String nombre, String apellido, String dni, int sueldo, int beneficios) {
        super(nombre, apellido, dni, sueldo);
        this.beneficios = beneficios;
    }

    @Override
    public void calcularBruto() {
        // El bruto del directivo suele ser su sueldo base + beneficios
        double brutoAnual = getSueldo() + beneficios;
        System.out.printf("Sueldo Bruto Anual (Directivo): %.2f€%n", brutoAnual);
    }

    @Override
    public void calcularNeto() {
        // Ejemplo: Aplicamos un IRPF alto (40%) al sueldo total
        double total = getSueldo() + beneficios;
        double netoAnual = total * 0.60;
        System.out.printf("Sueldo Neto Anual (Directivo): %.2f€%n", netoAnual);
    }

    @Override
    public boolean subriSalario(Trabajador trabajador, int incremento) {
        // Lógica: Un directivo puede subir el sueldo si el incremento es positivo
        if (incremento > 0) {
            int nuevoSueldo = trabajador.getSueldo() + incremento;
            trabajador.setSueldo(nuevoSueldo);
            System.out.println("Salario actualizado con éxito para: " + trabajador.getNombre());
            return true;
        }
        return false;
    }

    @Override
    public void metodoComun() {
        Regulador.super.metodoComun();
    }

    @Override
    public boolean subirSalario(Trabajador trabajador, int salario) {
        return false;
    }
}