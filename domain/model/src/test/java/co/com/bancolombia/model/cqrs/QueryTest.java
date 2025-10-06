package co.com.bancolombia.model.cqrs;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class QueryTest {

    @Test
    void isMarkerInterface() {
        assertTrue(Query.class.isInterface());
        assertEquals(0, Query.class.getDeclaredMethods().length);
    }
}
