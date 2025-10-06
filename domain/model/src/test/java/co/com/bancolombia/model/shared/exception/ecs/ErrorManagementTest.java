package co.com.bancolombia.model.shared.exception.ecs;

import org.junit.jupiter.api.Test;
import java.lang.reflect.Method;
import static org.junit.jupiter.api.Assertions.*;

class ErrorManagementTest {

    @Test
    void isInterfaceWithExpectedMethods() throws Exception {
        assertTrue(ErrorManagement.class.isInterface());

        String[] expected = { "statusCode", "message", "errorCode", "internalMessage", "logCode" };
        for (String name : expected) {
            Method m = ErrorManagement.class.getMethod(name);
            assertNotNull(m);
        }
        assertEquals(5, ErrorManagement.class.getDeclaredMethods().length);
    }
}
