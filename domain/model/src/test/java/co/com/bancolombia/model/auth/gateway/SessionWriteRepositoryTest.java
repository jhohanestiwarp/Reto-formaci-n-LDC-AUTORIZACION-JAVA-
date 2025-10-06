package co.com.bancolombia.model.auth.gateway;

import org.junit.jupiter.api.Test;
import reactor.core.publisher.Mono;

import java.lang.reflect.Method;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class SessionWriteRepositoryTest {

    @Test
    void createSignatureIsValid() throws Exception {
        assertTrue(SessionWriteRepository.class.isInterface());
        Method m = SessionWriteRepository.class.getMethod("create", UUID.class, UUID.class);
        assertEquals(Mono.class, m.getReturnType());
    }
}
