package model;

public interface Regulador {
    void crearEquipos(String nombreA, String nombreB);
    void listarEquipos();
    boolean puedeComenzarJuego();
    void comenzarJuego();
    EstadoJuego getEstado();
}
