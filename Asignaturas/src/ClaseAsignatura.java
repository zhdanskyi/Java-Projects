import java.util.ArrayList;

public class ClaseAsignatura {
    private int horasTamano;
    private ArrayList<String> conjuntoTemas;
    private String nombre;
    private tipo tipoAsignatura;
    private int perctotal;
    private


    public ClaseAsignatura(){

    }
    public ClaseAsignatura(int horasTamano, int conjuntoTemas,String nombre){
        this.nombre = nombre;
        this.conjuntoTemas = new ArrayList<>();
        this.nombre = nombre;

    }

    public void mostrarDatos(){
        System.out.println("horasTamano = " + horasTamano);
        System.out.println("conjuntoTemas = " + conjuntoTemas);
        System.out.println("nombre = " + nombre);
    }

    public int getHorasTamano() {
        return horasTamano;
    }

    public void setHorasTamano(int horasTamano) {
        this.horasTamano = horasTamano;
    }

    public ArrayList<String> getConjuntoTemas() {
        return conjuntoTemas;
    }

    public void setConjuntoTemas(ArrayList<String> conjuntoTemas) {
        this.conjuntoTemas = conjuntoTemas;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    //CLASE PROFESOR:
    class profesor{


        private String nombre,apellido;
        private int aniosDocencia;


    }
    //ENUM TIPOS:
    enum tipoAsignatura{
        LIBRE, TRONCAL,OPTATIVA;

    }
    //DIFICULTAD ASIGNATURA




}
