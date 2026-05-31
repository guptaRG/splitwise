package service.expense;

import entity.ExpenseEntity;
import entity.ExpenseParticipantEntity;
import model.bo.ExpenseParticipantBo;

import java.util.List;

public interface ExpenseSplitStrategy {
    List<ExpenseParticipantBo> splitExpense(List<ExpenseParticipantEntity> expenseParticipants, ExpenseEntity expense);
}
