package service.expense;

import entity.ExpenseEntity;
import entity.ExpenseParticipantEntity;
import entity.UserEntity;
import exception.InvalidRequestException;
import model.bo.ExpenseParticipantBo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class ExpenseEqualSplitStrategy implements ExpenseSplitStrategy {

    @Override
    public List<ExpenseParticipantBo> splitExpense(List<ExpenseParticipantEntity> expenseParticipants,
                                                   ExpenseEntity expense) {
        if (Objects.isNull(expenseParticipants) || expenseParticipants.isEmpty()) {
            throw new InvalidRequestException("Expense participants cannot be null");
        }
        if (Objects.isNull(expense)) {
            throw new InvalidRequestException("Expense cannot be null");
        }
        int participantsSize = expenseParticipants.size();
        List<ExpenseParticipantBo> participantBos = new ArrayList<>();
        long splitAmtPaise = expense.getTotalAmountPaidPaise()/participantsSize;
        int i = 0;
        UserEntity participant;
        long lastParticipantAmt = expense.getTotalAmountPaidPaise();
        for (; i < participantsSize; i++) {
            participant = expenseParticipants.get(i).getParticipant();
            if (i == participantsSize - 1) {
                splitAmtPaise = lastParticipantAmt;
            }
            if (participant != expense.getPayer()) {
                participantBos.add(new ExpenseParticipantBo(expense, participant, splitAmtPaise));
            }
            lastParticipantAmt -= splitAmtPaise;
        }
        return participantBos;
    }
}
