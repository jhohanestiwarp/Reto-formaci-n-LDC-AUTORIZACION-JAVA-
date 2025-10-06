package co.com.bancolombia.model.auth.value;

import co.com.bancolombia.model.shared.exception.ecs.BusinessException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PasswordTest {

    @Test
    void shouldCreateValidPassword() {
        Password password = new Password("12345678");
        assertEquals("12345678", password.value());
    }

    @Test
    void shouldFailOnWeakPassword() {
        assertThrows(BusinessException.class, () -> new Password("1234567"));
    }

    @Test
    void shouldFailOnNullPassword() {
        assertThrows(BusinessException.class, () -> new Password(null));
    }
}
