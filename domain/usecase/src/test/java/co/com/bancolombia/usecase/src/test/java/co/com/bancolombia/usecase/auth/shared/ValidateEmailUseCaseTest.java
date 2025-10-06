package co.com.bancolombia.usecase.src.test.java.co.com.bancolombia.usecase.auth.shared;

import co.com.bancolombia.model.shared.exception.ecs.BusinessException;
import co.com.bancolombia.usecase.auth.shared.ValidateEmailUseCase;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ValidateEmailUseCaseTest {

    @Test
    void validEmail() {
        var useCase = new ValidateEmailUseCase();
        assertEquals("user@example.com", useCase.execute("user@example.com").value());
    }

    @Test
    void invalidEmail() {
        var useCase = new ValidateEmailUseCase();
        assertThrows(BusinessException.class, () -> useCase.execute("bad"));
    }
}
