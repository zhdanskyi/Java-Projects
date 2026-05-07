public class Main {
    public static void main(String[] args) {
        GarajeController ej = new GarajeController();
        ej.obtenerTamanio();`
        ej.anandirCoche(new Object[]{"1234A", "Opel", "Corsa", 100, 100000});
        ej.anandirCoche(new Object[]{"1234B", "Opel", "Corsa", 100, 100000});
        ej.anandirCoche(new Object[]{"1234C", "Opel", "Corsa", 100, 100000});
        ej.anandirCoche(new Object[]{"1234D", "Opel", "Corsa", 100, 100000});
        ej.listarCoches();

    }
}