package exception;

public class CreateExpenseException extends RuntimeException {
    public CreateExpenseException(String cause) {
        super(String.format("Create expense failed because %s", cause));
    }
}
