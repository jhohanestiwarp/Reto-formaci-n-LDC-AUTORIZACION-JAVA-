package co.com.bancolombia.usecase.auth.signin;

import co.com.bancolombia.model.auth.gateway.SessionWriteRepository;
import co.com.bancolombia.model.auth.gateway.UserReadRepository;
import co.com.bancolombia.model.cqrs.ContextData;
import co.com.bancolombia.model.shared.exception.ecs.BusinessException;
import co.com.bancolombia.model.shared.exception.ecs.ConstantBusinessException;
import reactor.core.publisher.Mono;

import java.util.UUID;

public final class SignInUseCase {
    private final UserReadRepository userReadRepository;
    private final SessionWriteRepository sessionWriteRepository;

    public SignInUseCase(UserReadRepository userReadRepository, SessionWriteRepository sessionWriteRepository) {
        this.userReadRepository = userReadRepository;
        this.sessionWriteRepository = sessionWriteRepository;
    }

    public Mono<UUID> execute(ContextData contextData, String email, String password) {
        return userReadRepository.findByEmail(email)
                .switchIfEmpty(Mono.error(new BusinessException(ConstantBusinessException.USER_NOT_FOUND)))
                .flatMap(user -> user.password().value().equals(password)
                        ? Mono.just(user)
                        : Mono.error(new BusinessException(ConstantBusinessException.INVALID_CREDENTIALS)))
                .flatMap(user -> {
                    UUID sessionId = UUID.randomUUID();
                    return sessionWriteRepository.create(sessionId, user.id()).thenReturn(sessionId);
                });
    }
}
