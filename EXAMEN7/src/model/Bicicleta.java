package model;

public class Bicicleta {
    private int velocidades,pulgadas,precio;
    private String tamanio;
    private boolean estado;
    private double peso;
    Tipo tipo;



    //constructores
    public Bicicleta(int velocidades, int pulgadas, double peso, int precio, String tamanio, boolean estado, Tipo mtb) {
        this.velocidades = velocidades;
        this.pulgadas = pulgadas;
        this.peso = peso;
        this.precio = precio;
        this.tamanio = tamanio;
        this.estado = estado;
    }
    public Bicicleta(int velocidades,int pulgadas,double peso,int precio){
        this.velocidades = 0;
        this.pulgadas = 0;
        this.peso = 0;
        this.precio = 0;
        this.estado = true;
    }

    //metodos
    public void mostrarDatos(){
        System.out.println("velocidades = " + velocidades);
        System.out.println("pulgadas = " + pulgadas);
        System.out.println("peso = " + peso);
        System.out.println("precio = " + precio);
        System.out.println("tamanio = " + tamanio);
        System.out.println("estado = " + estado);
    }

    //getter y setter
    public int getVelocidades() {
        return velocidades;
    }

    public void setVelocidades(int velocidades) {
        this.velocidades = velocidades;
    }

    public int getPulgadas() {
        return pulgadas;
    }

    public void setPulgadas(int pulgadas) {
        this.pulgadas = pulgadas;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(int peso) {
        this.peso = peso;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public String getTamanio() {
        return tamanio;
    }

    public void setTamanio(String tamanio) {
        this.tamanio = tamanio;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }


    public  class BicicletaMTB extends Bicicleta{
        //Constructor
        public BicicletaMTB(int velocidades, int pulgadas, double peso, int precio, String tamanio, boolean estado) {
            super(velocidades, pulgadas, peso, precio, tamanio, estado, Tipo.MTB);
        }
        //metodos
        public void hacerCaballito(){
            System.out.println("Haciendo el caballito");
        }
        public void repararMTB(Bicicleta bicicleta){
            if (bicicleta.isEstado() == true){
                setVelocidades(+2);
                int random = (int)(Math.random()*100)*200;
                System.out.println(random);
                return;
            }
        }
    }

    public class BicicletaCarretera extends Bicicleta{
        //Constructor
        public BicicletaCarretera(int velocidades, int pulgadas, double peso, int precio, String tamanio, boolean estado) {
            super(velocidades, pulgadas, peso, precio, tamanio, estado, Tipo.MTB);
        }
        //Metodos
        public void modoSprint(){
            System.out.println("Entrando en modo sprint");
            velocidades++;
        }
    }
    public class BicicletaPaseo extends Bicicleta{
        //Constructor
        public BicicletaPaseo(int velocidades, int pulgadas, double peso, int precio, String tamanio, boolean estado) {
            super(velocidades, pulgadas, peso, precio, tamanio, estado, Tipo.MTB);
        }
        //Metodos
        public void ponerCesta(){
            System.out.println("Se ha colocado en cesta la bicicleta de paseo");
            velocidades--;


            }
        }
    }

