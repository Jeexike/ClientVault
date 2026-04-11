package databases.exceptions;

public class DatabaseConfigException extends Exception {
    public DatabaseConfigException(String message) {
        super(message);
    }

    public DatabaseConfigException(String message, Throwable cause) {
        super(message, cause);
    }
}
