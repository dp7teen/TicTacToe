package models;

import factory.BotStrategyFactory;
import strategies.botPlayingStrategies.BotStrategy;

public class Bot extends Player {
    private BotDifficulty difficulty;
    private BotStrategy strategy;

    public Bot(BotDifficulty difficulty) {
        super("Beep-Boop", new Symbol('o'), PlayerType.BOT);
        this.difficulty = difficulty;
        this.strategy = BotStrategyFactory.getBotStrategy(difficulty);
    }

    @Override
    public Move makeMove(Board board) {
        return strategy.makeMove(board);
    }
}
