package co.com.bancolombia.model.auth.value;

import co.com.bancolombia.model.shared.exception.ecs.BusinessException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmailTest {

    @Test
    void shouldCreateValidEmail() {
        Email email = new Email("user@example.com");
        assertEquals("user@example.com", email.value());
    }

    @Test
    void shouldFailOnInvalidEmail() {
        assertThrows(BusinessException.class, () -> new Email("invalid-email"));
    }

    @Test
    void shouldFailOnNullEmail() {
        assertThrows(BusinessException.class, () -> new Email(null));
    }
}