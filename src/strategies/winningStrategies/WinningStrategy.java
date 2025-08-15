package strategies.winningStrategies;

import models.Board;
import models.Move;

public interface WinningStrategy {
    boolean checkWinner(Move move, Board board);
}
