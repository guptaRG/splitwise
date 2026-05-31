package model.request;

import entity.UserEntity;

/**
 * @param expenseValue percent if split type is PERCENT, paise if split type is EXACT, null if split type is EQUAL
 */
public record CreateExpenseParticipantRequest(UserEntity participant, Long expenseValue) {
}
