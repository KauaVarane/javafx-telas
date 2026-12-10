package GestaoProdutos;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.stage.Stage;

public class GestaoProdutos extends Application {

    @Override
    public void start(Stage stage) {
        Label lblNome = new Label("Nome do produto:");
        Label lblQuantidade = new Label("Quantidade:");
        Label lblDimensoes = new Label("Dimensões:");
        Label lblPeso = new Label("Peso:");
        Label lblEstoque = new Label("Estoque:");

        TextField txtNome = new TextField();
        TextField txtQuantidade = new TextField();

        // Tres campos pequenos lado a lado para as dimensoes
        TextField txtAltura = new TextField();
        TextField txtLargura = new TextField();
        TextField txtProfundidade = new TextField();
        txtAltura.setPrefWidth(62);
        txtLargura.setPrefWidth(62);
        txtProfundidade.setPrefWidth(62);
        HBox dimensoes = new HBox(10, txtAltura, txtLargura, txtProfundidade);

        Slider sldPeso = new Slider(0, 100, 0);
        sldPeso.setMaxWidth(125);

        ComboBox<String> cmbEstoque = new ComboBox<>();
        cmbEstoque.getItems().addAll("Central", "Filial 1", "Filial 2", "Depósito");
        cmbEstoque.setPrefWidth(85);

        Button btnOk = new Button("Ok");
        Button btnCancel = new Button("Cancel");

        btnOk.setOnAction(e -> {
            System.out.println("Produto: " + txtNome.getText());
            System.out.println("Quantidade: " + txtQuantidade.getText());
            System.out.println("Dimensões: " + txtAltura.getText() + " x "
                    + txtLargura.getText() + " x " + txtProfundidade.getText());
            System.out.println("Peso: " + sldPeso.getValue());
            System.out.println("Estoque: " + cmbEstoque.getValue());
        });
        btnCancel.setOnAction(e -> stage.close());

        HBox botoes = new HBox(25, btnOk, btnCancel);

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(15));
        grid.setHgap(10);
        grid.setVgap(10);

        // A segunda coluna ocupa o espaco que sobrar
        ColumnConstraints col1 = new ColumnConstraints();
        col1.setMinWidth(150);
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setHgrow(Priority.ALWAYS);
        grid.getColumnConstraints().addAll(col1, col2);

        grid.add(lblNome, 0, 0);
        grid.add(txtNome, 1, 0);
        grid.add(lblQuantidade, 0, 1);
        grid.add(txtQuantidade, 1, 1);
        grid.add(lblDimensoes, 0, 2);
        grid.add(dimensoes, 1, 2);
        grid.add(lblPeso, 0, 3);
        grid.add(sldPeso, 1, 3);
        grid.add(lblEstoque, 0, 4);
        grid.add(cmbEstoque, 1, 4);
        grid.add(botoes, 0, 5, 2, 1);

        Scene scene = new Scene(grid, 565, 320);

        stage.setTitle("Gestão de Produtos");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}