package model;

public enum Estado {
    NUEVO(1.10),SEMINUEVO(1.05),USADO(1.0);
    private double incremento;

    Estado(double incremento){
        this.incremento = incremento;
    }
    public double getIncremento(){
        return incremento;
    }


}
