package co.com.bancolombia.model.auth.gateway;

import co.com.bancolombia.model.auth.model.User;
import org.junit.jupiter.api.Test;
import reactor.core.publisher.Mono;

import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;

class UserWriteRepositoryTest {

    @Test
    void saveSignatureIsValid() throws Exception {
        assertTrue(UserWriteRepository.class.isInterface());
        Method m = UserWriteRepository.class.getMethod("save", User.class);
        assertEquals(Mono.class, m.getReturnType());
        assertTrue(m.getGenericReturnType().getTypeName().contains("Void"));
    }
}
