package exceptions;

public class ErrorCreatingAccountException extends RuntimeException {
    public ErrorCreatingAccountException() {
    }

    public ErrorCreatingAccountException(String message) {
        super(message);
    }
}
