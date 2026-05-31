package service.expense;

import entity.ExpenseEntity;
import entity.ExpenseParticipantEntity;
import exception.CreateExpenseException;
import exception.UpdateUserBalanceException;
import model.request.CreateExpenseRequest;
import repository.inmemory.ExpenseParticipantRepository;
import repository.inmemory.ExpenseRepository;
import service.user.UserBalanceService;

import java.util.List;

public class ExpenseServiceImplV1 implements ExpenseService {
    private final ExpenseRepository expenseRepository;
    private final ExpenseParticipantRepository expenseParticipantRepository;
    private final ExpenseSplitStrategyFactory expenseSplitStrategyFactory;
    private final UserBalanceService userBalanceService;

    public ExpenseServiceImplV1(ExpenseRepository expenseRepository,
                                ExpenseParticipantRepository expenseParticipantRepository,
                                ExpenseSplitStrategyFactory expenseSplitStrategyFactory,
                                UserBalanceService userBalanceService) {
        this.expenseRepository = expenseRepository;
        this.expenseParticipantRepository = expenseParticipantRepository;
        this.expenseSplitStrategyFactory = expenseSplitStrategyFactory;
        this.userBalanceService = userBalanceService;
    }

    @Override
    public ExpenseEntity create(CreateExpenseRequest request) {
        synchronized (request.payer()) {
            ExpenseEntity expense = expenseRepository.save(new ExpenseEntity(request.payer(),
                    request.totalAmtPaidPaise(), request.splitType(), request.name(), request.description(),
                    request.location()));
            List<ExpenseParticipantEntity> expenseParticipants = request.expenseParticipants()
                    .stream()
                    .map(expenseParticipant -> new ExpenseParticipantEntity(expenseParticipant.participant(),
                            expense, expenseParticipant.expenseValue()))
                    .toList();
            try {
                expenseParticipants = expenseParticipantRepository.saveAll(expenseParticipants);
                userBalanceService.updateUserBalances(expenseSplitStrategyFactory
                        .getExpenseSplitStrategy(request.splitType()).splitExpense(expenseParticipants, expense));
                return expense;
            } catch (UpdateUserBalanceException e) {
                expenseRepository.delete(expense);
                expenseParticipants.forEach(expenseParticipantRepository::delete);
                throw new CreateExpenseException("failed to update user balances");
            } catch (Exception e) {
                expenseRepository.delete(expense);
                throw new CreateExpenseException("failed to save expense participants");
            }
        }
    }
}
