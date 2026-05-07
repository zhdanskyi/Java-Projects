import model.*;
import controller.Empresa;

public class Main {
    public static void main(String[] args) {
        // 1. Instanciamos la empresa (crea al Director "1234A" automáticamente)
        Empresa empresa = new Empresa();

        // 2. Creamos los candidatos
        // Constructor Jefe: nombre, apellido, dni, sueldo, nivelResponsabilidad
        Jefe jefe = new Jefe("Juan", "Jefe", "2345A", 40000, 3);

        // Constructor Asalariado: nombre, apellido, dni, sueldo, nPagas, irpf
        Asalariado asalariado = new Asalariado("Luis", "Asalariado", "345A", 25000, 14, 15);

        System.out.println("--- Iniciando contrataciones ---");

        // 3. El Director ("1234A") contrata al Jefe
        // Importante: En Empresa.java, 'contratarTrabajador' debe permitir que el Director sea el jefeDni
        empresa.contratarTrabajador("1234A", jefe);

        // 4. El Jefe ("2345A") contrata al Asalariado
        empresa.contratarTrabajador("2345A", asalariado);

        System.out.println("\n--- Datos de la Empresa ---");
        empresa.mostrarDatos();

        System.out.println("\n--- Listado de Salarios ---");
        empresa.mostrarSalarios();
    }
}