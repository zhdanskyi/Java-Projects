public class ClaseA {


     private String nombre;
     private int cantidad;


    public ClaseA(){

    }
    //desde la calse A no puedo acceder directamente a los atributos
    public void mostrarDatos(){
        System.out.println("nombre = " + nombre);
        System.out.println("cantidad = " + cantidad);
    }

    public ClaseA(String nombre, int cantidad) {
        this.nombre = nombre;
        this.cantidad = cantidad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }


    class ClaseB{
        //Son acccesibles los atributos y los metodos de la clase A;
        //tipo A y tipo B;
        private String nombreB;
        private int cantidadB;

        public ClaseB(String nombreB,int cantidadB){
            this.nombreB = nombreB;
            this.cantidadB = cantidadB;
        }


        public void mostrarDatosClaseB(){
            System.out.println("nombreB = " + nombreB);
            System.out.println("cantidadB = " + cantidadB);
        }



        public String getNombreB() {
            return nombreB;
        }

        public void setNombreB(String nombreB) {
            this.nombreB = nombreB;
        }

        public int getCantidadB() {
            return cantidadB;
        }

        public void setCantidadB(int cantidadB) {
            this.cantidadB = cantidadB;
        }

        public ClaseB(){

        }

    }
}
