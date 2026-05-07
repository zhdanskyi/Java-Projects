package exception;

public class NotaFueraDeRango extends RuntimeException {
    public NotaFueraDeRango(String message) {
        super(message);
    }
}
