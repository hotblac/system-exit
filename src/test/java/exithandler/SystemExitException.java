package exithandler;

public class SystemExitException extends RuntimeException {

    private final int statusCode;

    public SystemExitException(int statusCode) {
        this.statusCode = statusCode;
    }

    public int getStatusCode() {
        return statusCode;
    }
}
