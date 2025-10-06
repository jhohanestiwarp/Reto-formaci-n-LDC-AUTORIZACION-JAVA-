package co.com.bancolombia.model.shared.exception.ecs;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BusinessExceptionECSTest {

    @Test
    void messageComesFromConstant() {
        var ex = new BusinessExceptionECS(ConstantBusinessException.UNEXPECTED_ERROR);
        assertEquals("Error inesperado", ex.getMessage());
        assertEquals(ConstantBusinessException.UNEXPECTED_ERROR, ex.getConstant());
    }

    @Test
    void preservesCauseReference() {
        var cause = new IllegalStateException("x");
        var ex = new BusinessExceptionECS(ConstantBusinessException.INVALID_CREDENTIALS, cause);
        assertSame(cause, ex.getCause());
        assertEquals(ConstantBusinessException.INVALID_CREDENTIALS, ex.getConstant());
    }
}
