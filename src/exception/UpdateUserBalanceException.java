package exception;

public class UpdateUserBalanceException extends RuntimeException {

    public UpdateUserBalanceException(String cause) {
        super(String.format("Failed to update user balances because %s", cause));
    }
}
