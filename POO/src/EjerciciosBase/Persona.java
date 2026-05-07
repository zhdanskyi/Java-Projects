package EjerciciosBase;

import javax.imageio.plugins.jpeg.JPEGImageReadParam;

public class Persona {
    private String nombre;
    private String apeliido;
    private String dni;
    private int edad;
    private double peso;
    private int altura;

    public Persona(String nombre,String apeliido,String dni,int edad,double peso,int altura){
        this.nombre = nombre;
        this.apeliido = apeliido;
        this.dni = dni;
        this.edad = edad;
        this.peso = peso;
        this.altura = altura;
    }
   public Persona(String nombre,String apeliido,String dni,int edad){
        this(nombre,apeliido,dni,edad,0.0,0);

   }
   //nombre y apellidos:
   public Persona(String nombre,String apeliido){
        this(nombre,apeliido,"wer212312",0,0.0,0);
   }
   //constructor sin datos:
    public Persona(){
        this("datos por defecto","datos por defecto","123123x",0,0.0,0);
    }
    //metodo para mostrar datos:
    public void mostrarDatos(){
        System.out.println("DATOS DE LA PERSONA: ");
        System.out.println("Nombre: "+nombre);
        System.out.println("Apellido: "+apeliido);
        System.out.println("DNI: "+dni  );
        System.out.println("Edad: "+edad);
        System.out.println("Peso: "+ peso);
        System.out.println("Altura: "+altura);

    }



}
