import exithandler.ExitHandler;
import exithandler.SystemExitException;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ExitWithCodeTest {

    @BeforeAll
    static void beforeAll() {
        // Replace exit behaviour with an exception
        ExitWithCode.exitHandler = exitCode -> {throw new SystemExitException(exitCode);};
    }

    @AfterAll
    static void afterAll() {
        // Reset the exitHandler
        ExitWithCode.exitHandler = ExitHandler.SYSTEM_EXIT;
    }

    @Test
    public void noArgs_exitsNormally() {
        ExitWithCode.main(new String[]{});
        // Expect normal exit, no exception
    }

    @Test
    public void argZero_exitsWithExitCodeZero() {
        SystemExitException exitException = assertThrows(SystemExitException.class, () ->
                ExitWithCode.main(new String[]{"0"})
        );
        assertEquals(0, exitException.getStatusCode());
    }

    @Test
    public void argNegative_exitsWithNegativeCode() {
        SystemExitException exitException = assertThrows(SystemExitException.class, () ->
            ExitWithCode.main(new String[]{"-1"})
        );
        assertEquals(-1, exitException.getStatusCode());
    }

    @Test
    public void argPositive_exitsWithPositiveCode() {
        SystemExitException exitException = assertThrows(SystemExitException.class, () ->
            ExitWithCode.main(new String[]{"1"})
        );
        assertEquals(1, exitException.getStatusCode());
    }

    @Test
    public void nonNumericArg_exitsWithException() {
        assertThrows(NumberFormatException.class, () ->
            ExitWithCode.main(new String[]{"NaN"})
        );
    }
}