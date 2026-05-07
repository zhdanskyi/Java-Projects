package controller;

import model.*;
import java.util.HashMap;
import java.util.Map;

public class Empresa {

    // Cambiamos a Map (interfaz) para seguir buenas prácticas
    private Map<String, Persona> listaUsuarios;

    public Empresa() {
        this.listaUsuarios = new HashMap<>();
        // El director suele ser un Jefe o Trabajador según tu lógica de herencia
        Director director = new Director("Director1", "Apellido1", "1234A", 100);
        listaUsuarios.put(director.getDni(), director);
    }

    public void mostrarDatos() {
        for (Persona persona : listaUsuarios.values()) {
            persona.mostrarDatos();
        }
    }

    public void mostrarSalarios() {
        for (Persona persona : listaUsuarios.values()) {
            if (persona instanceof Trabajador t) {
                t.calcularBruto();
                t.calcularNeto();
                // Asumo que quieres ver el resultado
                System.out.println("DNI: " + t.getDni() + " - Salario: " + t.getSueldoNeto());
            }
        }
    }

    public void mostrarSalarios(String dni) {
        Persona persona = listaUsuarios.get(dni);
        if (persona == null) {
            System.out.println("Usuario no encontrado");
            return;
        }

        if (persona instanceof Trabajador t) {
            t.calcularBruto();
            t.calcularNeto();
            System.out.println("El salario de " + t.getNombre() + " es: " + t.getSueldoNeto());
        } else {
            System.out.println("La persona con DNI " + dni + " no es un trabajador.");
        }
    }

    public void darAyuda() {
        for (Persona persona : listaUsuarios.values()) {
            if (persona instanceof Autonomo a) {
                a.pedirAyuda();
            }
        }
    }

    public void darAyuda(String dni) {
        Persona persona = listaUsuarios.get(dni);
        if (persona instanceof Autonomo a) {
            a.pedirAyuda();
        } else if (persona == null) {
            System.out.println("No está en la lista");
        } else {
            System.out.println("Esta persona no es autónoma");
        }
    }

    public void contratarTrabajador(String dniJefe, Trabajador trabajador) {
        Persona jefePotencial = listaUsuarios.get(dniJefe);

        // Validaciones más claras
        if (jefePotencial == null) {
            System.out.println("Jefe no encontrado.");
            return;
        }

        if (!(jefePotencial instanceof Jefe jefe)) {
            System.out.println("La persona con DNI " + dniJefe + " no tiene permisos de Jefe.");
            return;
        }

        if (listaUsuarios.containsKey(trabajador.getDni())) {
            System.out.println("El trabajador ya existe en la empresa.");
            return;
        }

        // Si es jefe y el trabajador no es un jefe (según tu lógica)
        if (!(trabajador instanceof Jefe) && jefe.contratarTrabajador(trabajador)) {
            listaUsuarios.put(trabajador.getDni(), trabajador);
            System.out.println("Contratación exitosa: " + trabajador.getNombre());
        } else {
            System.out.println("Fallo en el proceso de contratación.");
        }
    }
}