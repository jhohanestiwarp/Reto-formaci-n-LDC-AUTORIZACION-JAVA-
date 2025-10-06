package co.com.bancolombia.usecase.src.test.java.co.com.bancolombia.usecase.auth.signup;

import co.com.bancolombia.model.auth.gateway.UserReadRepository;
import co.com.bancolombia.model.auth.gateway.UserWriteRepository;
import co.com.bancolombia.model.auth.model.User;
import co.com.bancolombia.model.auth.value.Email;
import co.com.bancolombia.model.auth.value.Password;
import co.com.bancolombia.model.cqrs.ContextData;
import co.com.bancolombia.model.shared.exception.ecs.BusinessException;
import co.com.bancolombia.usecase.auth.shared.ValidateEmailUseCase;
import co.com.bancolombia.usecase.auth.shared.ValidatePasswordUseCase;
import co.com.bancolombia.usecase.auth.signup.SignUpUseCase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import reactor.core.publisher.Mono;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import static org.junit.jupiter.api.Assertions.*;

class SignUpUseCaseTest {

    private InMemoryUsers users;
    private SignUpUseCase useCase;

    @BeforeEach
    void setUp() {
        users = new InMemoryUsers();
        useCase = new SignUpUseCase(users, users, new ValidateEmailUseCase(), new ValidatePasswordUseCase());
    }

    @Test
    void signupHappyPath() {
        ContextData contextData = new ContextData("mid","xid");
        assertDoesNotThrow(() -> useCase.execute(contextData, "new@example.com", "password8").block());
        assertNotNull(users.byEmail.get("new@example.com"));
    }

    @Test
    void signupDuplicateEmail() {
        users.save(new User(UUID.randomUUID(), new Email("dup@example.com"), new Password("password8"))).block();
        ContextData contextData = new ContextData("mid","xid");
        assertThrows(BusinessException.class, () -> useCase.execute(contextData, "dup@example.com", "password8").block());
    }

    @Test
    void signupInvalidEmail() {
        ContextData contextData = new ContextData("mid","xid");
        assertThrows(BusinessException.class, () -> useCase.execute(contextData, "bad", "password8").block());
    }

    @Test
    void signupWeakPassword() {
        ContextData contextData = new ContextData("mid","xid");
        assertThrows(BusinessException.class, () -> useCase.execute(contextData, "x@example.com", "short").block());
    }

    static class InMemoryUsers implements UserReadRepository, UserWriteRepository {
        Map<String, User> byEmail = new ConcurrentHashMap<>();
        Map<UUID, User> byId = new ConcurrentHashMap<>();

        @Override
        public Mono<User> findByEmail(String email) {
            return Mono.justOrEmpty(byEmail.get(email));
        }
        @Override
        public Mono<User> findById(UUID id) {
            return Mono.justOrEmpty(byId.get(id));
        }
        @Override
        public Mono<Void> save(User user) {
            byEmail.put(user.email().value(), user);
            byId.put(user.id(), user);
            return Mono.empty();
        }
    }
}
