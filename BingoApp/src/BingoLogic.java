import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BingoLogic {

    private List<Integer> numeros;

    public BingoLogic() {
        numeros = new ArrayList<>();
        for (int i = 1; i <= 75; i++) {
            numeros.add(i);
        }
        Collections.shuffle(numeros);
    }

    public int sacarNumero() {
        if (numeros.isEmpty()) {
            return -1; // No quedan números
        }
        return numeros.remove(0); // Retorna el siguiente número
    }
}
