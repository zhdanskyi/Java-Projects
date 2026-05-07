package model;

public class Casa {
    private double m2;
    private boolean piscina;
    private int habitaciones;
    private double m2ocupados;

    // CONSTRUCTORES
    public Casa(int m2, boolean piscina, int habitaciones, int m2ocupados) {
        this.m2 = m2;
        this.piscina = piscina;
        this.habitaciones = habitaciones;
        this.m2ocupados = m2ocupados; // antes lo estabas ignorando y ponías 0
    }

    public Casa(double m2) {
        this.m2 = m2;
        this.piscina = false;
        this.habitaciones = 0;
        this.m2ocupados = 0;
    }

    public Casa() {
        this.m2 = 0;
        this.piscina = false;
        this.habitaciones = 0;
        this.m2ocupados = 0;
    }

    //TODO piscina, habitacion(se crea en el terreno)
    public boolean construirHabitacion(double metros) {
        if (metros <= 0) return false;

        if (m2ocupados + metros <= m2) {
            m2ocupados += metros;
            habitaciones++;
            return true;
        }
        return false;
    }

    public boolean construirPiscina() {
        if (piscina) return false;
        piscina = true;
        return true;
    }

    // GETTERS / SETTERS
    public double getM2() {
        return m2;
    }

    public void setM2(double m2) {
        this.m2 = m2;
    }

    public boolean isPiscina() {
        return piscina;
    }

    public void setPiscina(boolean piscina) {
        this.piscina = piscina;
    }

    public int getHabitaciones() {
        return habitaciones;
    }

    public void setHabitaciones(int habitaciones) {
        this.habitaciones = habitaciones;
    }

    public double getM2ocupados() {
        return m2ocupados;
    }

    public void setM2ocupados(double m2ocupados) {
        this.m2ocupados = m2ocupados;
    }



    public  void mostrarDatos(){
        System.out.println("m2 = " + m2);
        System.out.println("piscina = " + piscina);
        System.out.println("habitaciones = " + habitaciones);
        System.out.println("m2ocupados = " + m2ocupados);


    }
    @Override
    public String toString() {
        return "Datos de la Casa: " +
                "\nMetros cuadrados: " + m2 +
                "\nHabitaciones: " + habitaciones +
                "\nPiscina: " + (piscina ? "Sí" : "No") +
                "\nM2 Ocupados: " + m2ocupados;
    }

}
