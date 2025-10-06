package co.com.bancolombia.auth;

import co.com.bancolombia.model.auth.gateway.SessionWriteRepository;
import co.com.bancolombia.model.auth.gateway.UserReadRepository;
import co.com.bancolombia.model.auth.gateway.UserWriteRepository;
import co.com.bancolombia.model.auth.model.User;
import co.com.bancolombia.model.auth.value.Email;
import co.com.bancolombia.model.auth.value.Password;
import co.com.bancolombia.model.cqrs.ContextData;
import co.com.bancolombia.model.shared.exception.ecs.BusinessException;
import co.com.bancolombia.model.shared.exception.ecs.ConstantBusinessException;
import co.com.bancolombia.usecase.auth.shared.ValidateEmailUseCase;
import co.com.bancolombia.usecase.auth.shared.ValidatePasswordUseCase;
import co.com.bancolombia.usecase.auth.signin.SignInUseCase;
import co.com.bancolombia.usecase.auth.signup.SignUpUseCase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import reactor.test.StepVerifier;

import java.lang.reflect.Field;
import java.util.Map;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class BeansTest {

    private Beans.UsersMemoryAdapter users;
    private Beans.SessionsMemoryAdapter sessions;
    private ValidateEmailUseCase vEmail;
    private ValidatePasswordUseCase vPass;
    private SignUpUseCase signUp;
    private SignInUseCase signIn;
    private final ContextData ctx = new ContextData("mid-1", "xid-1");

    @BeforeEach
    void setUp() {
        users = new Beans.UsersMemoryAdapter();
        sessions = new Beans.SessionsMemoryAdapter();
        vEmail = new ValidateEmailUseCase();
        vPass = new ValidatePasswordUseCase();
        signUp = new SignUpUseCase(users, users, vEmail, vPass);
        signIn = new SignInUseCase(users, sessions);
    }

    @Test
    void usersMemoryAdapter_saveAndFindByEmailAndId() {
        UUID id = UUID.randomUUID();
        User user = new User(id, new Email("u@test.com"), new Password("S3guro!2025"));

        StepVerifier.create(users.save(user)).verifyComplete();

        StepVerifier.create(users.findByEmail("u@test.com"))
                .assertNext(u -> assertEquals(id, u.id()))
                .verifyComplete();

        StepVerifier.create(users.findById(id))
                .assertNext(u -> assertEquals("u@test.com", u.email().value()))
                .verifyComplete();
    }

    @Test
    void sessionsMemoryAdapter_createStoresMapping() throws Exception {
        UUID sid = UUID.randomUUID();
        UUID uid = UUID.randomUUID();

        StepVerifier.create(sessions.create(sid, uid)).verifyComplete();

        Field f = Beans.SessionsMemoryAdapter.class.getDeclaredField("sessions");
        f.setAccessible(true);
        @SuppressWarnings("unchecked")
        Map<UUID, UUID> map = (Map<UUID, UUID>) f.get(sessions);
        assertEquals(uid, map.get(sid));
    }

    @Test
    void signUpThenSignIn_HappyPath() {
        StepVerifier.create(signUp.execute(ctx, "ada@example.com", "S3guro!2025"))
                .verifyComplete();

        StepVerifier.create(signIn.execute(ctx, "ada@example.com", "S3guro!2025"))
                .assertNext(sessionId -> {
                    assertNotNull(sessionId);
                    assertTrue(sessionId instanceof UUID);
                })
                .verifyComplete();
    }

    @Test
    void signUp_DuplicateEmail_FailsWith409() {
        StepVerifier.create(signUp.execute(ctx, "dup@example.com", "S3guro!2025"))
                .verifyComplete();

        StepVerifier.create(signUp.execute(ctx, "dup@example.com", "S3guro!2025"))
                .expectErrorSatisfies(err -> {
                    assertTrue(err instanceof BusinessException);
                    assertEquals(ConstantBusinessException.EMAIL_ALREADY_EXISTS,
                            ((BusinessException) err).getConstant());
                })
                .verify();
    }

    @Test
    void signIn_UserNotFound_404() {
        StepVerifier.create(signIn.execute(ctx, "nobody@example.com", "S3guro!2025"))
                .expectErrorSatisfies(err -> {
                    assertTrue(err instanceof BusinessException);
                    assertEquals(ConstantBusinessException.USER_NOT_FOUND,
                            ((BusinessException) err).getConstant());
                })
                .verify();
    }

    @Test
    void signIn_InvalidCredentials_401() {
        StepVerifier.create(signUp.execute(ctx, "neo@example.com", "S3guro!2025"))
                .verifyComplete();

        StepVerifier.create(signIn.execute(ctx, "neo@example.com", "m4l4clave"))
                .expectErrorSatisfies(err -> {
                    assertTrue(err instanceof BusinessException);
                    assertEquals(ConstantBusinessException.INVALID_CREDENTIALS,
                            ((BusinessException) err).getConstant());
                })
                .verify();
    }

    @Test
    void wiringTypesMatchBeansSignature() {

        UsersMemoryAdapter usersAdapter = new UsersMemoryAdapter();
        UserReadRepository read = usersAdapter;
        UserWriteRepository write = usersAdapter;
        SessionWriteRepository sess = new Beans.SessionsMemoryAdapter();

        assertNotNull(new SignUpUseCase(read, write, new ValidateEmailUseCase(), new ValidatePasswordUseCase()));
        assertNotNull(new SignInUseCase(read, sess));
    }

    // Alias para evitar escribir el nombre completo en el método anterior
    private static final class UsersMemoryAdapter extends Beans.UsersMemoryAdapter {}
}
