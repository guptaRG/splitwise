package service.expense;

import entity.ExpenseEntity;
import entity.ExpenseParticipantEntity;
import model.bo.ExpenseParticipantBo;
import util.NumberUtil;

import java.util.ArrayList;
import java.util.List;

public class ExpensePercentSplitStrategy implements ExpenseSplitStrategy {
    @Override
    public List<ExpenseParticipantBo> splitExpense(List<ExpenseParticipantEntity> expenseParticipants, ExpenseEntity expense) {
        int i = 0;
        long currentTotalOwed = 0;
        int l = expenseParticipants.size();
        List<ExpenseParticipantBo> bos = new ArrayList<>();
        for (; i < l; i++) {
            ExpenseParticipantEntity participant = expenseParticipants.get(i);
            long owedAmt;
            if (i == l - 1) {
                owedAmt = expense.getTotalAmountPaidPaise() - currentTotalOwed;
            } else {
                owedAmt = NumberUtil.applyPercentPoints(participant.getExpenseValue(),
                        expense.getTotalAmountPaidPaise());
            }
            if (participant.getParticipant() != expense.getPayer()) {
                bos.add(new ExpenseParticipantBo(expense, participant.getParticipant(), owedAmt));
            }
            currentTotalOwed += owedAmt;
        }
        return bos;
    }
}
