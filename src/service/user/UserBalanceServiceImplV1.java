package service.user;

import entity.UserBalanceEntity;
import entity.UserEntity;
import exception.EntityNotFoundException;
import exception.UpdateUserBalanceException;
import model.bo.ExpenseParticipantBo;
import repository.inmemory.UserBalanceRepository;
import repository.inmemory.UserRepository;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class UserBalanceServiceImplV1 implements UserBalanceService {
    private final UserBalanceRepository userBalanceRepository;
    private final UserRepository userRepo;

    public UserBalanceServiceImplV1(UserBalanceRepository userBalanceRepository, UserRepository userRepo) {
        this.userBalanceRepository = userBalanceRepository;
        this.userRepo = userRepo;
    }

    @Override
    public void updateUserBalances(List<ExpenseParticipantBo> expenseParticipantBos) {
        try {
            if (Objects.isNull(expenseParticipantBos)) {
                return;
            }
            for (ExpenseParticipantBo participant : expenseParticipantBos) {
                updateUserBalance(participant);
            }
        } catch (Exception e) {
            throw new UpdateUserBalanceException(e.getMessage());
        }
    }

    @Override
    public void updateUserBalance(ExpenseParticipantBo participant) {
        synchronized (participant.getParticipant()) {
            long owedAmtPaise = participant.getOwedAmtPaise();
            Optional<UserBalanceEntity> optionalPayerDebtBalance = userBalanceRepository.getByDebtorCreditor(
                    participant.getExpense().getPayer(), participant.getParticipant());
            synchronized (participant.getExpense().getPayer()) {
                if (optionalPayerDebtBalance.isPresent()) {
                    UserBalanceEntity payerDebtBalance = optionalPayerDebtBalance.get();
                    if (payerDebtBalance.getAmountPaise() >= owedAmtPaise) {
                        payerDebtBalance.setAmountPaise(payerDebtBalance.getAmountPaise() - owedAmtPaise);
                        owedAmtPaise = 0;
                    } else {
                        owedAmtPaise -= payerDebtBalance.getAmountPaise();
                        payerDebtBalance.setAmountPaise(0);
                    }
                    userBalanceRepository.update(payerDebtBalance);
                }
                if (owedAmtPaise > 0) {
                    UserBalanceEntity participantDebtBalance;
                    Optional<UserBalanceEntity> optionalParticipantDebtBalance =
                            userBalanceRepository.getByDebtorCreditor(participant.getParticipant(),
                                    participant.getExpense().getPayer());
                    if (optionalParticipantDebtBalance.isPresent()) {
                        participantDebtBalance = optionalParticipantDebtBalance.get();
                        participantDebtBalance.setAmountPaise(participantDebtBalance.getAmountPaise() + owedAmtPaise);
                        userBalanceRepository.update(participantDebtBalance);
                    } else {
                        participantDebtBalance = new UserBalanceEntity(participant.getParticipant(),
                                participant.getExpense().getPayer(), owedAmtPaise);
                        userBalanceRepository.save(participantDebtBalance);
                    }
                }
            }
        }
    }

    @Override
    public List<UserBalanceEntity> getAll() {
        return userBalanceRepository.getAll();
    }

    @Override
    public List<UserBalanceEntity> getAllByUserId(String userId) {
        Optional<UserEntity> user = userRepo.getById(userId);
        if (user.isEmpty()) {
            throw new EntityNotFoundException(UserEntity.class);
        }
        List<UserBalanceEntity> userBalanceList = userBalanceRepository.getByCreditor(user.get());
        userBalanceList.addAll(userBalanceRepository.getByDebtor(user.get()));
        return userBalanceList;
    }
}
