import model.Decodificador;
import model.Desencriptador;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) {

        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        Decodificador decodificador = new Decodificador();

        Desencriptador desencriptador = new Desencriptador();
        desencriptador.desencritpar();

        decodificador.decodificar(6);

    }
}
