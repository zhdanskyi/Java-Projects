package EjerciciosClase.Triginometria;

public class Circulo {
    private int radio;
    private double diametro,area;
    public Circulo(){}

  public Circulo(int radio,int diametro){
        this.radio = radio;
        this.diametro = diametro;
        calcularArea();
        calcularDiametro();
  }
  private void calcularDiametro(){
        diametro = 2*radio;
  }

  private void calcularArea(){
        this.area = 2*Math.PI*Math.pow(this.radio,2);

  }
  public void mostrarDatos(){
      System.out.println("radio = " + radio);
      System.out.println("diametro = " + diametro);
      System.out.println("area = " + area);
  }

    public int getRadio() {
        return radio;
    }

    public void setRadio(int radio) {
        this.radio = radio;
    }

    public double getDiametro() {
        return diametro;
    }

    public void setDiametro(int diametro) {
        this.diametro = diametro;
    }
}
