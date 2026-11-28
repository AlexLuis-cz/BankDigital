package exceptions;

public class UserFoundedException extends RuntimeException{
    public UserFoundedException() {
    }

    public UserFoundedException(String message) {
        super(message);
    }
}
