package strategies.winningStrategies;

import models.Board;
import models.Move;
import models.Symbol;

import java.util.HashMap;

public class ColWinningStrategy implements WinningStrategy {
    private HashMap<Integer, HashMap<Symbol, Integer>> cols = new HashMap<>();

    @Override
    public boolean checkWinner(Move move, Board board) {
        int col = move.getCell().getCol();
        Symbol symbol = move.getPlayer().getSymbol();

        if (!cols.containsKey(col)) {
            cols.put(col, new HashMap<>());
        }

        cols.get(col).put(
                symbol,
                cols.get(col).getOrDefault(symbol, 0) + 1
        );

        if (cols.get(col).get(symbol) == board.getDimension()) {
            return true;
        }
        return false;
    }
}
