package pt.ipbeja.app.ui;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Alert;
import javafx.scene.layout.GridPane;
import pt.ipbeja.app.model.TicTacToeGame;
import pt.ipbeja.app.model.View;
import pt.ipbeja.app.model.*;


/**
 * @author Rita Arrenega Ricardo
 * @author João Paulo Barros
 * @version 2021/03/12, 2022/03/26, 2024/03/15, 09/07/2025
 */

public class TicTacToeBoard extends GridPane implements View {

    private final TicTacToeGame gameModel;
    private TicTacToeButton[][] buttons;

    public TicTacToeBoard() {
        this.gameModel = new TicTacToeGame(this);
        this.createBoard();
    }

    @Override
    public void onBoardMarkChanged(Mark mark, Position position) {
        TicTacToeButton button = buttons[position.row()][position.col()];
        button.setMark(mark);
    }

    private void createBoard() {
        int rows = this.gameModel.getRows();
        int cols = this.gameModel.getCols();
        EventHandler<ActionEvent> handler = event -> {
            TicTacToeButton button = (TicTacToeButton) event.getSource();
            Position position = button.getPosition();
            TicTacToeBoard.this.gameModel.positionSelected(position);
            // ou apenas
            //game.positionSelected(position);
        };
        this.buttons = new TicTacToeButton[rows][cols];
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                TicTacToeButton button = new TicTacToeButton(new Position(row, col));
                button.setOnAction(handler);
                this.add(button, col, row);
                buttons[row][col] = button;
            }
        }
    }

    @Override
    public void onGameWon(Player player) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, "O jogador " + player + " venceu!");
        alert.showAndWait();
        System.exit(0);
    }

    @Override
    public void onGameDraw() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, "O jogo terminou empatado.");
        alert.showAndWait();
        System.exit(0);
    }

    public void updatePlays(String text){
        Alert alert = new Alert(Alert.AlertType.INFORMATION, "número de jogadas:");
        alert.showAndWait();


        }
    }



















