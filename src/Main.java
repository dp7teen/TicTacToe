import controllers.GameController;
import exceptions.InvalidMoveException;
import exceptions.InvalidPlayerCountException;
import exceptions.InvalidPlayerSymbolException;
import models.*;
import strategies.winningStrategies.WinningStrategy;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        GameController gameController = new GameController();
        int boardSize = 3;

        Player p1 = new Human("Vithya", new Symbol('x'));
        Player p2 = new Human("Devi",  new Symbol('o'));

        Game game = null;

        try {
            game = gameController.startGame(
                    boardSize,
                    List.of(p1, p2),
                    List.of(Rules.ROWS, Rules.COLUMNS, Rules.DIAGONALS)
            );
        }
        catch (InvalidPlayerCountException | InvalidPlayerSymbolException e) {
            System.err.println(e.getMessage());
        }


        while (gameController.getGameState(game).equals(GameState.IN_PROGRESS)) {
            gameController.showBoard(game);

            try {
                gameController.makeMove(game);
            } catch (InvalidMoveException e) {
                System.err.println(e.getMessage());
            }
        }

        if (gameController.getGameState(game).equals(GameState.ENDED)) {
            gameController.showBoard(game);
            System.out.println("Winner is " + gameController.getWinner(game));
        }
        else if (gameController.getGameState(game).equals(GameState.DRAW)) {
            gameController.showBoard(game);
            System.out.println("The Game has been drawn");
        }

    }
}