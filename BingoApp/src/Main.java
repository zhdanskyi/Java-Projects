import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import static jdk.internal.org.jline.terminal.Terminal.MouseTracking.Button;

public class Main extends Application {

    private BingoLogic bingo = new BingoLogic();  // Lógica separada
    private Label displayNumero = new Label("Presiona para sacar un número");

    @Override
    public void start(Stage stage) {
        // Tablero simple 1–75
        GridPane grid = new GridPane();
        int n = 1;
        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 15; col++) {
                Label lbl = new Label(String.valueOf(n++));
                lbl.setMinSize(30, 20);
                grid.add(lbl, col, row);
            }
        }

        Button btnSacar = new Button("Sacar número");
        btnSacar.setOnAction(e -> {
            int numero = bingo.sacarNumero();
            if (numero == -1)
                displayNumero.setText("¡No quedan números!");
            else
                displayNumero.setText("Número: " + numero);
        });

        BorderPane root = new BorderPane();
        root.setCenter(grid);
        root.setTop(displayNumero);
        root.setBottom(btnSacar);

        Scene scene = new Scene(root, 600, 300);
        stage.setScene(scene);
        stage.setTitle("Bingo Simple");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
