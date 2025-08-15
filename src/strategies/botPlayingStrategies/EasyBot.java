package strategies.botPlayingStrategies;

import models.Board;
import models.Cell;
import models.CellState;
import models.Move;

import java.util.List;

public class EasyBot implements BotStrategy {

    @Override
    public Move makeMove(Board board) {
        for (int i = 0; i < board.getDimension(); i++) {
            for (int j =  0; j < board.getDimension(); j++) {
                if (board.getBoard().get(i).get(j).getState() == CellState.EMPTY) {
                    return new Move(null, new Cell(i, j));
                }
            }
        }
        return null;
    }
}
