package Model;

public class Persona {

    private String nombre;
    private String apellido;
    private String dni;
    private int numero;

    public Persona(String nombre, String apellido, int numero, String dni) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.numero = numero;
        this.dni = dni;
    }

    // Getters
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public int getNumero() { return numero; }
    public String getDni() { return dni; }

    // Setters
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public void setNumero(int numero) { this.numero = numero; }
    public void setDni(String dni) { this.dni = dni; }

    public String toString() {
        return nombre + " " + apellido + " | Tel: " + numero + " | DNI: " + dni;
    }
}
