package co.com.bancolombia.model.cqrs;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CommandTest {

    @Test
    void isMarkerInterface() {
        assertTrue(Command.class.isInterface());
        assertEquals(0, Command.class.getDeclaredMethods().length);
    }
}
