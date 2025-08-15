package controllers;

import exceptions.InvalidMoveException;
import exceptions.InvalidPlayerCountException;
import exceptions.InvalidPlayerSymbolException;
import models.Game;
import models.GameState;
import models.Player;
import models.Rules;
import strategies.winningStrategies.WinningStrategy;

import java.util.List;

public class GameController {

    public Game startGame(int dimension,
                          List<Player> players,
                          List<Rules> rules)
                            throws InvalidPlayerCountException, InvalidPlayerSymbolException {
        return Game.getBuilder()
                .setDimension(dimension)
                .setPlayers(players)
                .setRules(rules)
                .build();
    }

    public void makeMove(Game game) throws InvalidMoveException {
        game.makeMove();
    }

    public void showBoard(Game game) {
        game.showBoard();
    }

    public String getWinner(Game game) {
        return game.getWinner().getName();
    }

    public GameState getGameState(Game game) {
        return game.getGameState();
    }
}
