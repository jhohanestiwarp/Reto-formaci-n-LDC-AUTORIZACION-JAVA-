package co.com.bancolombia.model.auth.model;

import co.com.bancolombia.model.auth.value.Email;
import co.com.bancolombia.model.auth.value.Password;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @Test
    void shouldCreateUserRecord() {
        UUID id = UUID.randomUUID();
        Email email = new Email("user@example.com");
        Password password = new Password("password8");

        User user = new User(id, email, password);

        assertEquals(id, user.id());
        assertEquals("user@example.com", user.email().value());
        assertEquals("password8", user.password().value());
    }
}
