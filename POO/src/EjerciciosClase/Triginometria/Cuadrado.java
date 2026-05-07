package EjerciciosClase.Triginometria;

public class Cuadrado {
    private int Base,Altura,Area;
    public Cuadrado(){}

    public Cuadrado(int Base,int Altura,int Area){
        this.Base = Base;
        this.Altura = Altura;
        this.Area = Area;
        calcularArea();
    }

    private void calcularArea(){
        this.Area = 2*Base+2*Altura;
    }


    public int getBase() {
        return Base;
    }

    public void setBase(int base) {
        Base = base;
    }

    public int getAltura() {
        return Altura;
    }

    public void setAltura(int altura) {
        Altura = altura;
    }

    public int getArea() {
        return Area;
    }

    public void setArea(int area) {
        Area = area;
    }
}
