package strategies.botPlayingStrategies;

import models.Board;
import models.Move;

public interface BotStrategy {
    Move makeMove(Board board);
}
