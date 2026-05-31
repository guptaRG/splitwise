package service.expense;

import exception.InvalidRequestException;
import model.enums.SplitType;

import java.util.EnumMap;

public class ExpenseSplitStrategyFactory {
    private static final EnumMap<SplitType, ExpenseSplitStrategy> expenseSplitStrategyMap =
            new EnumMap<>(SplitType.class);
    static {
        expenseSplitStrategyMap.put(SplitType.EQUAL, new ExpenseEqualSplitStrategy());
        expenseSplitStrategyMap.put(SplitType.PERCENT, new ExpensePercentSplitStrategy());
        expenseSplitStrategyMap.put(SplitType.EXACT, new ExpenseExactSplitStrategy());
    }

    public ExpenseSplitStrategyFactory() {}

    public ExpenseSplitStrategy getExpenseSplitStrategy(SplitType splitType) {
        if (!expenseSplitStrategyMap.containsKey(splitType)) {
            throw new InvalidRequestException(String.format("Invalid split type %s passed", splitType));
        }
        return expenseSplitStrategyMap.get(splitType);
    }
}
