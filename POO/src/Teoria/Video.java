package Teoria;

public class Video {
    //atributos - caracteristicas
    //PRIVADAS obligatoriamento(encapsulamiento)
    private String titulo, descripcion;
    private int duracion, segundoActual;

    //metodos - funcionamiento - constructores
    public Video(){}

    public Video(String titulo,String descripcion,int duracion){
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.duracion = duracion;
        //this.segundoActual = 0;
    }
    public void reproducir(){
        System.out.println("Reproduciendo video");
        this.segundoActual +=10;
    }
    //metodo get para poder acceder a datos private:

    public int getSegundoActual(){
        return segundoActual;
    }
    public void irAlInicio(){
        System.out.println("el video  va a volver al incnio");
        this.segundoActual = 0;
    }

    public int getDuracion() {
        return duracion;
    }

    public String getTitulo() {
        return titulo;
    }
}
