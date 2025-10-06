package co.com.bancolombia.usecase.auth.signup;

import co.com.bancolombia.model.auth.gateway.UserReadRepository;
import co.com.bancolombia.model.auth.gateway.UserWriteRepository;
import co.com.bancolombia.model.auth.model.User;
import co.com.bancolombia.model.cqrs.ContextData;
import co.com.bancolombia.model.shared.exception.ecs.BusinessException;
import co.com.bancolombia.model.shared.exception.ecs.ConstantBusinessException;
import co.com.bancolombia.usecase.auth.shared.ValidateEmailUseCase;
import co.com.bancolombia.usecase.auth.shared.ValidatePasswordUseCase;
import reactor.core.publisher.Mono;
import java.util.UUID;

public final class SignUpUseCase {
    private final UserReadRepository userReadRepository;
    private final UserWriteRepository userWriteRepository;
    private final ValidateEmailUseCase validateEmailUseCase;
    private final ValidatePasswordUseCase validatePasswordUseCase;

    public SignUpUseCase(UserReadRepository userReadRepository,
                         UserWriteRepository userWriteRepository,
                         ValidateEmailUseCase validateEmailUseCase,
                         ValidatePasswordUseCase validatePasswordUseCase) {
        this.userReadRepository = userReadRepository;
        this.userWriteRepository = userWriteRepository;
        this.validateEmailUseCase = validateEmailUseCase;
        this.validatePasswordUseCase = validatePasswordUseCase;
    }

    public Mono<Void> execute(ContextData contextData, String email, String password) {
        var emailVo = validateEmailUseCase.execute(email);
        var passwordVo = validatePasswordUseCase.execute(password);
        return userReadRepository.findByEmail(emailVo.value())
                .flatMap(existingUser -> Mono.<Void>error(new BusinessException(ConstantBusinessException.EMAIL_ALREADY_EXISTS)))
                .switchIfEmpty(userWriteRepository.save(new User(UUID.randomUUID(), emailVo, passwordVo)));
    }
}
