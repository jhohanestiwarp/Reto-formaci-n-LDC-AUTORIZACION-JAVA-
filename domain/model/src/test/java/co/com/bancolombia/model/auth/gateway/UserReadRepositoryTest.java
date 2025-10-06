package co.com.bancolombia.model.auth.gateway;

import co.com.bancolombia.model.auth.model.User;
import org.junit.jupiter.api.Test;
import reactor.core.publisher.Mono;

import java.lang.reflect.Method;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class UserReadRepositoryTest {

    @Test
    void findByEmailAndFindByIdSignaturesAreValid() throws Exception {
        assertTrue(UserReadRepository.class.isInterface());

        Method byEmail = UserReadRepository.class.getMethod("findByEmail", String.class);
        Method byId = UserReadRepository.class.getMethod("findById", UUID.class);

        assertEquals(Mono.class, byEmail.getReturnType());
        assertEquals(Mono.class, byId.getReturnType());

        assertTrue(byEmail.getGenericReturnType().getTypeName().contains(User.class.getName()));
        assertTrue(byId.getGenericReturnType().getTypeName().contains(User.class.getName()));
    }
}
