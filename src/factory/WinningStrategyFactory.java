package factory;

import models.Rules;
import registries.WinningStrategiesRegistry;
import strategies.winningStrategies.WinningStrategy;

public class WinningStrategyFactory {
    public static WinningStrategy getWinningStrategy(Rules rules,
                                                     WinningStrategiesRegistry registry) {
        return  registry.get(rules);
    }
}
