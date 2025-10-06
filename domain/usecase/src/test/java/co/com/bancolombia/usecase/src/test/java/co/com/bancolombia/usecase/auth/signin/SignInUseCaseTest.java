package co.com.bancolombia.usecase.src.test.java.co.com.bancolombia.usecase.auth.signin;

import co.com.bancolombia.model.auth.gateway.SessionWriteRepository;
import co.com.bancolombia.model.auth.gateway.UserReadRepository;
import co.com.bancolombia.model.auth.model.User;
import co.com.bancolombia.model.auth.value.Email;
import co.com.bancolombia.model.auth.value.Password;
import co.com.bancolombia.model.cqrs.ContextData;
import co.com.bancolombia.model.shared.exception.ecs.BusinessException;
import co.com.bancolombia.usecase.auth.signin.SignInUseCase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import reactor.core.publisher.Mono;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import static org.junit.jupiter.api.Assertions.*;

class SignInUseCaseTest {

    private InMemoryUsers users;
    private InMemorySessions sessions;
    private SignInUseCase useCase;

    @BeforeEach
    void setUp() {
        users = new InMemoryUsers();
        sessions = new InMemorySessions();
        useCase = new SignInUseCase(users, sessions);
    }

    @Test
    void signinHappyPath() {
        users.save(new User(UUID.randomUUID(), new Email("user@example.com"), new Password("password8"))).block();
        ContextData contextData = new ContextData("mid","xid");
        UUID sessionId = useCase.execute(contextData, "user@example.com", "password8").block();
        assertNotNull(sessionId);
        assertTrue(sessions.sessions.containsKey(sessionId));
    }

    @Test
    void signinUserNotFound() {
        ContextData contextData = new ContextData("mid","xid");
        assertThrows(BusinessException.class, () -> useCase.execute(contextData, "nope@example.com", "password8").block());
    }

    @Test
    void signinInvalidCredentials() {
        users.save(new User(UUID.randomUUID(), new Email("user2@example.com"), new Password("password8"))).block();
        ContextData contextData = new ContextData("mid","xid");
        assertThrows(BusinessException.class, () -> useCase.execute(contextData, "user2@example.com", "wrongpass").block());
    }

    static class InMemoryUsers implements UserReadRepository {
        Map<String, User> byEmail = new ConcurrentHashMap<>();
        Map<UUID, User> byId = new ConcurrentHashMap<>();

        public Mono<Void> save(User user) {
            byEmail.put(user.email().value(), user);
            byId.put(user.id(), user);
            return Mono.empty();
        }

        @Override
        public Mono<User> findByEmail(String email) {
            return Mono.justOrEmpty(byEmail.get(email));
        }

        @Override
        public Mono<User> findById(UUID id) {
            return Mono.justOrEmpty(byId.get(id));
        }
    }

    static class InMemorySessions implements SessionWriteRepository {
        Map<UUID, UUID> sessions = new ConcurrentHashMap<>();
        @Override
        public Mono<Void> create(UUID sessionId, UUID userId) {
            sessions.put(sessionId, userId);
            return Mono.empty();
        }
    }
}
