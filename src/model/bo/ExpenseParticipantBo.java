package model.bo;

import entity.ExpenseEntity;
import entity.UserEntity;

public class ExpenseParticipantBo {
    private final ExpenseEntity expense;
    private final UserEntity participant;
    private final long owedAmtPaise; // amt owed by the participant in paise after applying the split strategy

    public ExpenseParticipantBo(ExpenseEntity expense, UserEntity participant, long owedAmtPaise) {
        this.expense = expense;
        this.participant = participant;
        this.owedAmtPaise = owedAmtPaise;
    }

    public ExpenseEntity getExpense() {
        return expense;
    }

    public UserEntity getParticipant() {
        return participant;
    }

    public long getOwedAmtPaise() {
        return owedAmtPaise;
    }
}
