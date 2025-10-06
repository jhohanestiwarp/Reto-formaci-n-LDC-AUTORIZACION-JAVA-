package co.com.bancolombia.auth;

import co.com.bancolombia.model.auth.gateway.SessionWriteRepository;
import co.com.bancolombia.model.auth.gateway.UserReadRepository;
import co.com.bancolombia.model.auth.gateway.UserWriteRepository;
import co.com.bancolombia.model.auth.model.User;
import co.com.bancolombia.usecase.auth.shared.ValidateEmailUseCase;
import co.com.bancolombia.usecase.auth.shared.ValidatePasswordUseCase;
import co.com.bancolombia.usecase.auth.signin.SignInUseCase;
import co.com.bancolombia.usecase.auth.signup.SignUpUseCase;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Mono;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Configuration
public class Beans {

  @Bean
  ValidateEmailUseCase validateEmail() {
    return new ValidateEmailUseCase();
  }

  @Bean
  ValidatePasswordUseCase validatePassword() {
    return new ValidatePasswordUseCase();
  }

  @Bean
  UsersMemoryAdapter usersMemoryAdapter() {
    return new UsersMemoryAdapter();
  }

  @Bean("userReadRepo")
  UserReadRepository userReadRepo(UsersMemoryAdapter usersMemoryAdapter) {
    return usersMemoryAdapter;
  }

  @Bean("userWriteRepo")
  UserWriteRepository userWriteRepo(UsersMemoryAdapter usersMemoryAdapter) {
    return usersMemoryAdapter;
  }

  @Bean
  SessionWriteRepository sessionRepo() {
    return new SessionsMemoryAdapter();
  }

  @Bean
  SignUpUseCase signUp(@Qualifier("userReadRepo") UserReadRepository userReadRepository,
                       @Qualifier("userWriteRepo") UserWriteRepository userWriteRepository,
                       ValidateEmailUseCase validateEmailUseCase,
                       ValidatePasswordUseCase validatePasswordUseCase) {
    return new SignUpUseCase(userReadRepository, userWriteRepository, validateEmailUseCase, validatePasswordUseCase);
  }

  @Bean
  SignInUseCase signIn(@Qualifier("userReadRepo") UserReadRepository userReadRepository,
                       SessionWriteRepository sessionWriteRepository) {
    return new SignInUseCase(userReadRepository, sessionWriteRepository);
  }

  static class UsersMemoryAdapter implements UserReadRepository, UserWriteRepository {
    private final Map<String, User> usersByEmail = new ConcurrentHashMap<>();
    private final Map<UUID, User> usersById = new ConcurrentHashMap<>();

    @Override
    public Mono<User> findByEmail(String email) {
      return Mono.justOrEmpty(usersByEmail.get(email));
    }

    @Override
    public Mono<User> findById(UUID id) {
      return Mono.justOrEmpty(usersById.get(id));
    }

    @Override
    public Mono<Void> save(User user) {
      usersByEmail.put(user.email().value(), user);
      usersById.put(user.id(), user);
      return Mono.empty();
    }
  }

  static final class SessionsMemoryAdapter implements SessionWriteRepository {
    private final Map<UUID, UUID> sessions = new ConcurrentHashMap<>();
    @Override
    public Mono<Void> create(UUID sessionId, UUID userId) {
      sessions.put(sessionId, userId);
      return Mono.empty();
    }
  }
}
