package entity;

import exception.NotNullException;

import java.util.Objects;

public class ExpenseParticipantEntity extends BaseEntity {
    private final UserEntity participant;
    private final ExpenseEntity expense;
    // percent if split type is PERCENT, paise if split type is EXACT, null if split type is EQUAL
    private Long expenseValue;

    public ExpenseParticipantEntity(UserEntity participant, ExpenseEntity expense, Long expenseValue) {
        if (Objects.isNull(participant)) {
            throw new NotNullException("participant");
        }
        if (Objects.isNull(expense)) {
            throw new NotNullException("expense");
        }
        this.participant = participant;
        this.expense = expense;
        this.expenseValue = expenseValue;
    }

    public UserEntity getParticipant() {
        return participant;
    }

    public ExpenseEntity getExpense() {
        return expense;
    }

    public Long getExpenseValue() {
        return expenseValue;
    }

    public void setExpenseValue(Long expenseValue) {
        this.expenseValue = expenseValue;
    }

    @Override
    public String toString() {
        return "ExpenseParticipantEntity{" +
                "participant=" + participant +
                ", expense=" + expense +
                ", expenseValue=" + expenseValue +
                '}';
    }
}
