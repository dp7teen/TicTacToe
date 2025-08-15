package factory;

import models.BotDifficulty;
import strategies.botPlayingStrategies.BotStrategy;
import strategies.botPlayingStrategies.EasyBot;

public class BotStrategyFactory {
    public static BotStrategy getBotStrategy(BotDifficulty difficulty) {
        switch (difficulty) {
            case EASY: return new EasyBot();
            default:
                throw new IllegalStateException("Unexpected value: " + difficulty);
        }
    }
}
