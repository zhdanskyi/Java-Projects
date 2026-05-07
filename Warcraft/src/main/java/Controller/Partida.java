package Controller;

import model.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Partida implements model.Regulador {

    private Equipo equipoA;
    private Equipo equipoB;
    private EstadoJuego estado = EstadoJuego.CONFIGURANDO_EQUIPOS;
    private int turno = 0; // 0=EquipoA, 1=EquipoB
    private final Scanner sc = new Scanner(System.in);

    public Partida() {}

    // Menu principal
    public void iniciarMenuConsola() {
        int op = -1;
        while (op != 0) {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("1. Crear equipos");
            System.out.println("2. Agregar personaje");
            System.out.println("3. Listar equipos");
            System.out.println("4. Buscar personaje");
            System.out.println("5. Comenzar juego");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");

            op = leerInt();

            if (op == 1) menuCrearEquipos();

            else if (op == 2) menuAgregarPersonaje();

            else if (op == 3) listarEquipos();

            else if (op == 4) menuBuscarPersonaje();

            else if (op == 5) comenzarJuego();

        }
    }

    private void menuCrearEquipos() {
        System.out.print("Nombre Equipo A: ");
        String a = sc.nextLine();
        System.out.print("Nombre Equipo B: ");
        String b = sc.nextLine();
        equipoA = new Equipo(a);
        equipoB = new Equipo(b);
        System.out.println("Equipos inicializados.");
    }

    private void menuAgregarPersonaje() {
        if (equipoA == null) { System.out.println("Primero crea los equipos.");
            return;
        }

        System.out.print("A que equipo? (1." + equipoA.getNombre() + " / 2." + equipoB.getNombre() + "): ");
        Equipo dest = (leerInt() == 1) ? equipoA : equipoB;

        System.out.print("Nombre del personaje: ");
        String nom = sc.nextLine();
        System.out.println("Tipo: 1.Mago 2.Clerigo 3.Arquero 4.Guerrero 5.Soldado");
        int tipo = leerInt();

        Personaje p = null;
        if (tipo == 1) p = new Mago(nom, 100, EspecialidadMagia.BLANCA);

        else if (tipo == 2) p = new Clerigo(nom, 100);


        else if (tipo == 3) p = new Arquero(nom, 90, 4, 10);
        else if (tipo == 4) p = new Guerrero(nom, 130, 15, 1);

        else if (tipo == 5) p = new Soldado(nom, 120);


        if (p != null) {
            dest.getMiembros().add(p);
            System.out.println(nom + " anadido");
        }
    }

    private void menuBuscarPersonaje() {
        if (equipoA == null) return;
        System.out.print("Introduce nombre a buscar: ");
        String busqueda = sc.nextLine().toLowerCase();

        List<Personaje> todos = new ArrayList<>();
        todos.addAll(equipoA.getMiembros());
        todos.addAll(equipoB.getMiembros());

        boolean encontrado = false;
        for (Personaje p : todos) {
            if (p.getNombre().toLowerCase().contains(busqueda)) {
                System.out.println("Encontrado: " + p.infoBasica() + " en equipo " +
                        (equipoA.getMiembros().contains(p) ? equipoA.getNombre() : equipoB.getNombre()));
                encontrado = true;
            }
        }
        if (!encontrado) System.out.println("No se encontro ningun personaje.");
    }

    @Override
    public void comenzarJuego() {
        if (!puedeComenzarJuego()) {
            System.out.println("Error, Cada equipo debe tener al menos 1 personaje de cada tipo.");
            return;
        }

        estado = EstadoJuego.EN_CURSO;
        while (estado == EstadoJuego.EN_CURSO) {
            Equipo act = (turno == 0) ? equipoA : equipoB;
            Equipo riv = (turno == 0) ? equipoB : equipoA;

            System.out.println("\n-------------------------");
            System.out.println("TURNO: " + act.getNombre());
            System.out.println("-------------------------");
            System.out.println("1. Jugar con mago");
            System.out.println("2. Jugar con clerigo");
            System.out.println("3. Jugar con arquero");
            System.out.println("4. Jugar con guerrero");
            System.out.println("5. Jugar con soldado");
            int sel = leerInt();

            ejecutarTurnoPersonaje(sel, act, riv);

            // Mostrar info de todos despues de cada turno
            mostrarEstadoEquipos();

            comprobarFinJuego(act, riv);
            if (estado == EstadoJuego.EN_CURSO) turno = (turno == 0) ? 1 : 0;
        }
    }

    private void ejecutarTurnoPersonaje(int sel, Equipo act, Equipo riv) {
        if (sel == 1) turnoMago(act, riv);
        else if (sel == 2) turnoClerigo(act, riv);

        else if (sel == 3) turnoArquero(act, riv);

        else if (sel == 4) turnoGuerrero(act, riv);

        else if (sel == 5) turnoSoldado(act, riv);

    }

    //  Logica de cada personaje

    private void turnoMago(Equipo act, Equipo riv) {
        Mago m = buscarVivo(act, Mago.class);
        if (m == null) { System.out.println("No hay mago vivo.");
            return;
        }

        System.out.println("1.Curar aliado 2.Sanar equipo 3.Hechizo masivo");

        int op = leerInt();

        if (op == 1) m.curarPersonaje(elegirObjetivo("aliado", act));

        else if (op == 2) m.conjuroSanacionEquipo(act.getMiembros());

        else if (op == 3) m.lanzarHechizoEquipoContrario(riv.getMiembros());

    }

    private void turnoClerigo(Equipo act, Equipo riv) {
        Clerigo c = buscarVivo(act, Clerigo.class);
        if (c == null) { System.out.println("No hay clerigo vivo.");
            return;
        }
        c.curarPersonaje(elegirObjetivo("aliado", act));
    }

    private void turnoArquero(Equipo act, Equipo riv) {
            Arquero a = buscarVivo(act, Arquero.class);
        if (a == null) { System.out.println("No hay arquero vivo.");
            return;
        }
        a.atacar(elegirObjetivo("enemigo", riv));
    }

    private void turnoGuerrero(Equipo act, Equipo riv) {
        Guerrero g = buscarVivo(act, Guerrero.class);
        if (g == null) { System.out.println("No hay guerrero vivo.");
            return;
        }
        g.atacar(elegirObjetivo("enemigo", riv));

    }

    private void turnoSoldado(Equipo act, Equipo riv) {
        Soldado s = buscarVivo(act, Soldado.class);
        if (s == null) { System.out.println("No hay soldado vivo.");
            return;
        }
        s.atacar(elegirObjetivo("enemigo", riv));
    }

    //Utilidades

    private <T> T buscarVivo(Equipo eq, Class<T> tipo) {
        for (Personaje p : eq.getMiembros()) {


            if (tipo.isInstance(p) && p.estaVivo()) return tipo.cast(p);

        }
        return null;
    }

    private Personaje elegirObjetivo(String msg, Equipo eq) {
        List<Personaje> vivos = new ArrayList<>();


        for (Personaje p : eq.getMiembros()) if (p.estaVivo()) vivos.add(p);

        System.out.println("Elegir " + msg + ":");

        for (int i = 0; i < vivos.size(); i++) {

            System.out.println(i + ". " + vivos.get(i).getNombre());

        }
        int idx = leerInt();

        return (idx >= 0 && idx < vivos.size()) ? vivos.get(idx) : null;

    }

    private void mostrarEstadoEquipos() {
        System.out.println("\nESTADO DE LOS EQUIPOS");
        equipoA.listar();

        // Asumiendo que Equipo.listar() muestra nombre, vida y extrass
        System.out.println();

        equipoB.listar();
    }

    private void comprobarFinJuego(Equipo act, Equipo riv) {
        if (riv.todosMuertos()) {
            System.out.println("EL EQUIPO " + act.getNombre() + " HA GANADO");
            estado = EstadoJuego.FINALIZADA;

        } else if (act.todosMuertos()) {


            System.out.println("EL EQUIPO " + riv.getNombre() + " HA GANADO!");
            estado = EstadoJuego.FINALIZADA;

        }
    }

    private int leerInt() {
        try { return Integer.parseInt(sc.nextLine().trim()); } catch (Exception e) {
            return -1;
        }
    }

    @Override public void crearEquipos(String a, String b) {

    } // No usado por menu manual
    @Override public void listarEquipos() { mostrarEstadoEquipos(); }



    @Override public boolean puedeComenzarJuego() {

        if (equipoA == null || equipoB == null)
            return false;


        return tieneTodos(equipoA) && tieneTodos(equipoB);
    }

    private boolean tieneTodos(Equipo eq) {

        return buscarVivo(eq, Mago.class) != null && buscarVivo(eq, Clerigo.class) != null &&
                buscarVivo(eq, Arquero.class) != null && buscarVivo(eq, Guerrero.class) != null &&

                buscarVivo(eq, Soldado.class) != null;

    }

    @Override public EstadoJuego getEstado() { return estado; }
}