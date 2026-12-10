package CadastroContatos;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.stage.Stage;

public class CadastroContatos extends Application {

    @Override
    public void start(Stage stage) {
        Label lblId = new Label("Id:");
        Label lblNome = new Label("Nome:");
        Label lblTelefone = new Label("Telefone:");

        TextField txtId = new TextField();
        TextField txtNome = new TextField();
        TextField txtTelefone = new TextField();

        Button btnSalvar = new Button("Salvar");
        Button btnPesquisar = new Button("Pesquisar");

        btnSalvar.setOnAction(e -> {
            System.out.println("Salvando contato...");
            System.out.println("Id: " + txtId.getText());
            System.out.println("Nome: " + txtNome.getText());
            System.out.println("Telefone: " + txtTelefone.getText());
        });
        btnPesquisar.setOnAction(e ->
            System.out.println("Pesquisando contato com Id: " + txtId.getText()));

        HBox botoes = new HBox(2, btnSalvar, btnPesquisar);

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(10));
        grid.setHgap(10);
        grid.setVgap(10);

        // A segunda coluna (campos de texto) ocupa o espaco que sobrar
        ColumnConstraints col1 = new ColumnConstraints();
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setHgrow(Priority.ALWAYS);
        grid.getColumnConstraints().addAll(col1, col2);

        grid.add(lblId, 0, 0);
        grid.add(txtId, 1, 0);
        grid.add(lblNome, 0, 1);
        grid.add(txtNome, 1, 1);
        grid.add(lblTelefone, 0, 2);
        grid.add(txtTelefone, 1, 2);
        grid.add(botoes, 0, 3, 2, 1);

        Scene scene = new Scene(grid, 540, 210);

        stage.setTitle("Agenda de Contatos");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}