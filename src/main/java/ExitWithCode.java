import exithandler.ExitHandler;

public class ExitWithCode {

    // By default, use System.exit but allow behaviour to be overridden in tests.
    static ExitHandler exitHandler = ExitHandler.SYSTEM_EXIT;

    public static void main(String[] args) {
        if (args.length < 1) return;

        int statusCode = Integer.parseInt(args[0]);
        exitHandler.exit(statusCode);
    }
}
