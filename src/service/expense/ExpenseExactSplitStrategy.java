package service.expense;

import entity.ExpenseEntity;
import entity.ExpenseParticipantEntity;
import model.bo.ExpenseParticipantBo;

import java.util.List;
import java.util.stream.Collectors;

public class ExpenseExactSplitStrategy implements ExpenseSplitStrategy {
    @Override
    public List<ExpenseParticipantBo> splitExpense(List<ExpenseParticipantEntity> expenseParticipants,
                                                   ExpenseEntity expense) {
        return expenseParticipants.stream()
                .filter(expenseParticipant -> expenseParticipant.getParticipant() != expense.getPayer())
                .map(expenseParticipant -> new ExpenseParticipantBo(expense, expenseParticipant.getParticipant(),
                        expenseParticipant.getExpenseValue()))
                .toList();
    }
}
