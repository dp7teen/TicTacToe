package strategies.winningStrategies;

import models.Board;
import models.Move;
import models.Symbol;

import java.util.HashMap;

public class DiagonalWinningStrategy implements WinningStrategy {
    private HashMap<Symbol, Integer> leftDia = new HashMap<>();
    private HashMap<Symbol, Integer> rightDia = new HashMap<>();

    @Override
    public boolean checkWinner(Move move,  Board board) {
        int row = move.getCell().getRow();
        int col = move.getCell().getCol();
        Symbol symbol = move.getPlayer().getSymbol();

        if(row == col) {
            leftDia.put(symbol, leftDia.getOrDefault(symbol, 0) + 1);

            if (leftDia.get(symbol) == board.getDimension()) {
                return true;
            }
        }

        if (row + col == board.getDimension()-1) {
            rightDia.put(symbol, rightDia.getOrDefault(symbol, 0) + 1);

            if (rightDia.get(symbol) == board.getDimension()) {
                return true;
            }
        }

        return false;
    }
}
