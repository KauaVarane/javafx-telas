package AgendaContatos;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class AgendaContatos extends Application {

    @Override
    public void start(Stage stage) {
        Label lblTelefone = new Label("Entre com o numero do telefone:");
        Label lblNome = new Label("Entre com o seu nome:");

        TextField txtTelefone = new TextField();
        TextField txtNome = new TextField();
        txtTelefone.setPrefWidth(300);
        txtNome.setPrefWidth(300);

        Button btnOk = new Button("Ok");
        Button btnCancel = new Button("Cancel");

        btnOk.setOnAction(e -> {
            System.out.println("Telefone: " + txtTelefone.getText());
            System.out.println("Nome: " + txtNome.getText());
        });
        btnCancel.setOnAction(e -> stage.close());

        HBox botoes = new HBox(10, btnOk, btnCancel);

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(15));
        grid.setHgap(10);
        grid.setVgap(10);

        grid.add(lblTelefone, 0, 0);
        grid.add(txtTelefone, 1, 0);
        grid.add(lblNome, 0, 1);
        grid.add(txtNome, 1, 1);
        grid.add(botoes, 0, 2, 2, 1);

        Scene scene = new Scene(grid, 540, 210);

        stage.setTitle("Agenda de Contatos");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}