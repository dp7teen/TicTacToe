package strategies.winningStrategies;

import models.Board;
import models.Move;
import models.Symbol;

import java.util.HashMap;
import java.util.HashSet;

public class RowWinningStrategy implements WinningStrategy {
    private HashMap<Integer, HashMap<Symbol, Integer>> rows = new HashMap<>();

    @Override
    public boolean checkWinner(Move move, Board board) {
        int row = move.getCell().getRow();
        Symbol symbol = move.getPlayer().getSymbol();

        if (!rows.containsKey(row)) {
            rows.put(row, new HashMap<>());
        }

        rows.get(row).put(
                symbol,
                rows.get(row).getOrDefault(symbol, 0) + 1
        );

        if (rows.get(row).get(symbol) == board.getDimension()) {
            return true;
        }
        return false;
    }
}
