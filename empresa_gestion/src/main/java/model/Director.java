package model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Director extends Persona {

    private int percEmpresa;

    public Director(String nombre, String apellido, String dni, int percEmpresa) {
        super(nombre, apellido, dni);
        this.percEmpresa = percEmpresa;
    }

    public Director() {
    }

    // --- LÓGICA DE GESTIÓN (TODOs) ---

    /**
     * El director puede contratar a cualquier tipo de perfil alto (Jefe o Directivo)
     */
    public boolean contratarAltosCargos(Trabajador trabajador) {
        if (trabajador instanceof Jefe || trabajador instanceof Directivo) {
            System.out.println("Director aprobando alta de alto cargo: " + trabajador.getNombre());
            return true;
        }
        System.out.println("Este perfil no requiere aprobación directa del Director.");
        return false;
    }

    /**
     * El director tiene potestad para despedir perfiles que otros no pueden
     */
    public void despedirAltoCargo(Trabajador trabajador) {
        if (trabajador instanceof Jefe || trabajador instanceof Directivo) {
            System.out.println("El Director ha ejecutado el despido de: " + trabajador.getNombre());
            // Aquí la lógica de borrado la suele llevar la clase Empresa
        } else {
            System.out.println("El Director solo gestiona despidos de altos cargos.");
        }
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("% participación empresa = " + percEmpresa + "%");
    }
}