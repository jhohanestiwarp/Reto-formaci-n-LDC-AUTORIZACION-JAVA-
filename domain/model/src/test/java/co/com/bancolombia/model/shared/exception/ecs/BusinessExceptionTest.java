package co.com.bancolombia.model.shared.exception.ecs;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BusinessExceptionTest {

    @Test
    void wrapsConstant() {
        var ex = new BusinessException(ConstantBusinessException.INVALID_EMAIL_FORMAT);
        assertEquals("Formato de email inválido", ex.getMessage());
        assertEquals(ConstantBusinessException.INVALID_EMAIL_FORMAT, ex.getConstant());
    }

    @Test
    void unexpectedErrorMessage() {
        var ex = new BusinessException(ConstantBusinessException.UNEXPECTED_ERROR);
        assertEquals("Error inesperado", ex.getMessage());
    }
}
