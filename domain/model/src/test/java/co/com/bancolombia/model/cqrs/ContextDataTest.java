package co.com.bancolombia.model.cqrs;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ContextDataTest {

    @Test
    void storesMessageIdAndXRequestId() {
        ContextData ctx = new ContextData("mid-123", "xid-456");
        assertEquals("mid-123", ctx.messageId());
        assertEquals("xid-456", ctx.xRequestId());
    }

    @Test
    void isRecordWithTwoComponentsAndEquality() {
        assertTrue(ContextData.class.isRecord());
        assertEquals(2, ContextData.class.getRecordComponents().length);
        ContextData a = new ContextData("m", "x");
        ContextData b = new ContextData("m", "x");
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }
}
