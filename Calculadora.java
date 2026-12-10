package Calculadora;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Calculadora extends Application {

    @Override
    public void start(Stage stage) {

        TextField visor = new TextField("0");
        visor.setAlignment(Pos.CENTER_RIGHT);
        visor.setEditable(false);
        visor.setPrefWidth(120);

        Button btnCE = new Button("CE");
        btnCE.setPrefSize(52, 26);

        HBox painelTopo = new HBox(8, visor, btnCE);
        painelTopo.setAlignment(Pos.CENTER_LEFT);

        String[][] teclas = {
                { "1", "2", "3", "+" },
                { "4", "5", "6", "-" },
                { "7", "8", "9", "*" },
                { ",", "0", "=", "/" }
        };

        GridPane painelTeclas = new GridPane();
        painelTeclas.setHgap(8);
        painelTeclas.setVgap(8);

        for (int linha = 0; linha < teclas.length; linha++) {
            for (int coluna = 0; coluna < teclas[linha].length; coluna++) {
                Button botao = new Button(teclas[linha][coluna]);
                botao.setPrefSize(42, 26);
                painelTeclas.add(botao, coluna, linha);
            }
        }

        VBox root = new VBox(10, painelTopo, painelTeclas);
        root.setPadding(new Insets(10));

        Scene scene = new Scene(root, 220, 215);

        stage.setTitle("Calculator");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
