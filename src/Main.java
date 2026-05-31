import entity.UserEntity;
import model.enums.SplitType;
import model.request.CreateExpenseParticipantRequest;
import model.request.CreateExpenseRequest;
import repository.inmemory.ExpenseParticipantRepository;
import repository.inmemory.ExpenseRepository;
import repository.inmemory.UserBalanceRepository;
import repository.inmemory.UserRepository;
import service.expense.ExpenseService;
import service.expense.ExpenseServiceImplV1;
import service.expense.ExpenseSplitStrategyFactory;
import service.user.UserBalanceService;
import service.user.UserBalanceServiceImplV1;
import service.user.UserService;
import service.user.UserServiceImplV1;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            // Repository init
            UserRepository userRepo = new UserRepository();
            ExpenseRepository expenseRepository = new ExpenseRepository();
            ExpenseParticipantRepository expenseParticipantRepository = new ExpenseParticipantRepository();
            UserBalanceRepository userBalanceRepo = new UserBalanceRepository();

            // Service init
            UserService uSvc = new UserServiceImplV1(userRepo);
            UserBalanceService userBalanceService = new UserBalanceServiceImplV1(userBalanceRepo, userRepo);
            ExpenseService expenseService = new ExpenseServiceImplV1(expenseRepository, expenseParticipantRepository,
                    new ExpenseSplitStrategyFactory(), userBalanceService);

            // Entity init
            UserEntity user1 = uSvc.create("A", null, null);
            UserEntity user2 = uSvc.create("B", null, null);
            UserEntity user3 = uSvc.create("C", null, null);
            UserEntity user4 = uSvc.create("D", null, null);

            System.out.println("SHOW " + userBalanceService.getAll().toString());

            System.out.println("SHOW " + userBalanceService.getAllByUserId(user1.getId()).toString());

            CreateExpenseRequest c1 = new CreateExpenseRequest(user1,
                    List.of(new CreateExpenseParticipantRequest(user1, null),
                            new CreateExpenseParticipantRequest(user2, null),
                            new CreateExpenseParticipantRequest(user3, null),
                            new CreateExpenseParticipantRequest(user4, null)), SplitType.EQUAL, 100000,
                    "Expense1", null, null, null);
            expenseService.create(c1);

            System.out.println(userBalanceService.getAllByUserId(user4.getId()).toString());

            System.out.println(userBalanceService.getAllByUserId(user1.getId()).toString());

            CreateExpenseRequest c2 = new CreateExpenseRequest(user1,
                    List.of(new CreateExpenseParticipantRequest(user2, 37000L),
                            new CreateExpenseParticipantRequest(user3, 88000L)), SplitType.EXACT, 125000,
                    "Expense2", null, null, null);
            expenseService.create(c2);

            System.out.println(userBalanceService.getAll());

            CreateExpenseRequest c3 = new CreateExpenseRequest(user4,
                    List.of(new CreateExpenseParticipantRequest(user1, 4000L),
                            new CreateExpenseParticipantRequest(user2, 2000L),
                            new CreateExpenseParticipantRequest(user3, 2000L),
                            new CreateExpenseParticipantRequest(user4, 2000L)), SplitType.PERCENT, 120000,
                    "Expense3", null, null, null);
            expenseService.create(c3);

            System.out.println(userBalanceService.getAllByUserId(user1.getId()));

            System.out.println(userBalanceService.getAll());

        } catch (Exception e) {
            System.out.printf("Failed: %s\n", e.getMessage());
        }
    }
}
