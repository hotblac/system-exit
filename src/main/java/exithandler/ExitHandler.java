package exithandler;

@FunctionalInterface
public interface ExitHandler {

    ExitHandler SYSTEM_EXIT = System::exit;

    void exit(int statusCode);
}
