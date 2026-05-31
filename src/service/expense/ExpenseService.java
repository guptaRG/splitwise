package service.expense;

import entity.ExpenseEntity;
import entity.UserEntity;
import model.enums.SplitType;
import model.request.CreateExpenseRequest;

import java.util.List;

public interface ExpenseService {
    ExpenseEntity create(CreateExpenseRequest request);
}
