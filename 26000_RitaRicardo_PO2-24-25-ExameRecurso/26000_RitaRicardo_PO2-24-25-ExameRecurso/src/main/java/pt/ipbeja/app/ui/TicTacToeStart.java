package pt.ipbeja.app.ui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Start GUI version
 * @author Diogo Pina Manique
 * @version 12/03/2021
 */

public class TicTacToeStart extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        TicTacToeBoard board = new TicTacToeBoard();
        Scene scene = new Scene(board);
        stage.setScene(scene);
        stage.show();
    }

}
