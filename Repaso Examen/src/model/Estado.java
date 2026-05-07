package model;

public enum Estado {
    NUEVO(1.10), SEMINUEVO(1.05), USADO(1.00);

    private final double incremento;

    Estado(double incremento) {
        this.incremento = incremento;
    }

    public double getIncremento() {
        return incremento;
    }
}