package service.user;

import entity.UserBalanceEntity;
import entity.UserEntity;
import model.bo.ExpenseParticipantBo;

import java.util.List;

public interface UserBalanceService {
    void updateUserBalances(List<ExpenseParticipantBo> expenseParticipantEntities);
    void updateUserBalance(ExpenseParticipantBo participant);
    List<UserBalanceEntity> getAll();
    List<UserBalanceEntity> getAllByUserId(String userId);
}
