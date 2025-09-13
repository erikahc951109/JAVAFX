package ui;

import dao.AcrosticoDAO;
import model.Acrostico;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class PlumaLibreApp extends Application {

    private AcrosticoDAO dao = new AcrosticoDAO();
    private ObservableList<Acrostico> lista;

    private TableView<Acrostico> table;

    @Override
    public void start(Stage stage) {
        lista = FXCollections.observableArrayList(dao.listar());

        Label lblPalabra = new Label("Palabra base:");
        TextField txtPalabra = new TextField();

        Label lblContenido = new Label("Contenido:");
        TextArea txtContenido = new TextArea();

        Button btnAgregar = new Button("Agregar");
        btnAgregar.setOnAction(e -> {
            String palabra = txtPalabra.getText();
            String contenido = txtContenido.getText();
            if (!palabra.isEmpty() && !contenido.isEmpty()) {
                Acrostico acr = new Acrostico(1, palabra, contenido);
                dao.insertar(acr);
                lista.setAll(dao.listar());
                txtPalabra.clear();
                txtContenido.clear();
            }
        });

        table = new TableView<>();
        TableColumn<Acrostico, String> colPalabra = new TableColumn<>("Palabra");
        colPalabra.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getPalabraBase()));
        TableColumn<Acrostico, String> colContenido = new TableColumn<>("Contenido");
        colContenido.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getContenido()));
        table.getColumns().addAll(colPalabra, colContenido);
        table.setItems(lista);

        Button btnEliminar = new Button("Eliminar seleccionado");
        btnEliminar.setOnAction(e -> {
            Acrostico seleccionado = table.getSelectionModel().getSelectedItem();
            if (seleccionado != null) {
                dao.eliminar(seleccionado.getId());
                lista.setAll(dao.listar());
            }
        });

        VBox form = new VBox(5, lblPalabra, txtPalabra, lblContenido, txtContenido, btnAgregar);
        form.setPadding(new Insets(10));

        VBox right = new VBox(5, table, btnEliminar);
        right.setPadding(new Insets(10));
        right.setPrefWidth(400);

        HBox root = new HBox(10, form, right);
        root.setPadding(new Insets(10));

        Scene scene = new Scene(root, 700, 400);
        stage.setTitle("Pluma Libre - Erika (JavaFX)");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
