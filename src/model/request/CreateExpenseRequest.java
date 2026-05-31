package model.request;

import constants.IntegerConstants;
import entity.UserEntity;
import exception.InvalidRequestException;
import exception.NotNullException;
import model.enums.SplitType;

import java.util.List;
import java.util.Objects;

/**
 * @param location comma separated lat lng
 */
public record CreateExpenseRequest(UserEntity payer, List<CreateExpenseParticipantRequest> expenseParticipants,
                                   SplitType splitType, long totalAmtPaidPaise, String name, String description,
                                   String location, List<String> imageLocations) {
    public CreateExpenseRequest {
        if (Objects.isNull(payer)) {
            throw new NotNullException("payer");
        }
        if (Objects.isNull(expenseParticipants)) {
            throw new NotNullException("expenseParticipants");
        }
        if (expenseParticipants.size() == 1 && expenseParticipants.get(0).participant() == payer) {
            throw new InvalidRequestException("Payer is the only participant");
        }
        validateSplit();
    }

    private void validateSplit() {
        if ((splitType == SplitType.EXACT || splitType == SplitType.PERCENT) &&
                expenseParticipants.stream().anyMatch(expenseParticipant ->
                        Objects.isNull(expenseParticipant.expenseValue()))) {
            throw new InvalidRequestException("Invalid split request with null expense values");
        }
        if (splitType == SplitType.EXACT &&
                expenseParticipants
                        .stream()
                        .mapToLong(CreateExpenseParticipantRequest::expenseValue)
                        .sum() != totalAmtPaidPaise) {
            throw new InvalidRequestException("Total split of participants is not equal to the total amount paid");
        }
        if (splitType == SplitType.PERCENT &&
                expenseParticipants
                        .stream()
                        .mapToLong(CreateExpenseParticipantRequest::expenseValue)
                        .sum() != IntegerConstants.Percent100) {
            throw new InvalidRequestException("Total percent split of participants is not equal to 100%");
        }
    }
}
