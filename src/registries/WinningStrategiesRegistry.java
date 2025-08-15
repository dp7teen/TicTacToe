package registries;

import models.Rules;
import strategies.winningStrategies.WinningStrategy;

import java.util.HashMap;

public class WinningStrategiesRegistry {
    private HashMap<Rules, WinningStrategy> registry = new HashMap<>();

    public void add(Rules rule, WinningStrategy strategy) {
        registry.put(rule, strategy);
    }

    public WinningStrategy get(Rules rule) {
        return registry.get(rule);
    }
}
