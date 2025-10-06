package co.com.bancolombia.usecase.src.test.java.co.com.bancolombia.usecase.auth.shared;

import co.com.bancolombia.model.shared.exception.ecs.BusinessException;
import co.com.bancolombia.usecase.auth.shared.ValidatePasswordUseCase;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ValidatePasswordUseCaseTest {

    @Test
    void validPassword() {
        var useCase = new ValidatePasswordUseCase();
        assertEquals("password8", useCase.execute("password8").value());
    }

    @Test
    void weakPassword() {
        var useCase = new ValidatePasswordUseCase();
        assertThrows(BusinessException.class, () -> useCase.execute("short"));
    }
}
