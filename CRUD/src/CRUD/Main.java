package CRUD;

import javafx.application.Application;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Main extends Application {

    TableView<Usuario> tabla;
    TextField txtNombre, txtEmail;

    @Override
    public void start(Stage stage) {

        // Campos
        txtNombre = new TextField();
        txtNombre.setPromptText("Nombre");

        txtEmail = new TextField();
        txtEmail.setPromptText("Email");

        // Botones
        Button btnAgregar = new Button("Agregar");
        Button btnActualizar = new Button("Actualizar");
        Button btnEliminar = new Button("Eliminar");

        btnAgregar.setOnAction(e -> agregar());
        btnActualizar.setOnAction(e -> actualizar());
        btnEliminar.setOnAction(e -> eliminar());

        // Tabla
        tabla = new TableView<>();
        TableColumn<Usuario, String> colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getNombre()));

        TableColumn<Usuario, String> colEmail = new TableColumn<>("Email");
        colEmail.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getEmail()));

        TableColumn<Usuario, Number> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getId()));

        tabla.getColumns().addAll(colId, colNombre, colEmail);

        cargarTabla();

        // Layout
        VBox root = new VBox(10);
        root.setPadding(new Insets(10));
        root.getChildren().addAll(
                txtNombre, txtEmail,
                new HBox(10, btnAgregar, btnActualizar, btnEliminar),
                tabla
        );

        Scene scene = new Scene(root, 400, 400);
        stage.setTitle("CRUD JavaFX");
        stage.setScene(scene);
        stage.show();
    }

    private void cargarTabla() {
        ObservableList<Usuario> lista = UsuarioDAO.listar();
        tabla.setItems(lista);
    }

    private void agregar() {
        Usuario u = new Usuario(txtNombre.getText(), txtEmail.getText());
        UsuarioDAO.insertar(u);
        cargarTabla();
        limpiar();
    }

    private void actualizar() {
        Usuario u = tabla.getSelectionModel().getSelectedItem();
        if (u != null) {
            u.setNombre(txtNombre.getText());
            u.setEmail(txtEmail.getText());
            UsuarioDAO.actualizar(u);
            cargarTabla();
            limpiar();
        }
    }

    private void eliminar() {
        Usuario u = tabla.getSelectionModel().getSelectedItem();
        if (u != null) {
            UsuarioDAO.eliminar(u.getId());
            cargarTabla();
            limpiar();
        }
    }

    private void limpiar() {
        txtNombre.clear();
        txtEmail.clear();
    }

    public static void main(String[] args) {
        launch(args);
    }
}


