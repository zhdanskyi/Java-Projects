package EjerciciosClase.Triginometria;

public class Triangulo {
    private int Base,Altura,Area;

    public Triangulo(){}

    public Triangulo(int Base,int Altura,int Area){
        this.Altura = Altura;
        this.Base = Base;
        this.Area = Area;
    }

    public Integer mostrarArea(int Base,int Atura){
        int areaTriangulo = (Base / Altura)/2;
        return areaTriangulo;
    }
    public void mostarDatos(){
        System.out.println("Base = " + Base);
        System.out.println("Altura = " + Altura);
        System.out.println("Area = " + Area);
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
