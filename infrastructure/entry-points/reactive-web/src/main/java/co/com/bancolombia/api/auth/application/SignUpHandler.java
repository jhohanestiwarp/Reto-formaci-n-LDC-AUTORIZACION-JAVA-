package co.com.bancolombia.api.auth.application;

import co.com.bancolombia.api.auth.domain.SignUpRequest;
import co.com.bancolombia.model.cqrs.ContextData;
import co.com.bancolombia.model.shared.exception.ecs.BusinessException;
import co.com.bancolombia.model.shared.exception.ecs.ConstantBusinessException;
import co.com.bancolombia.usecase.auth.signup.SignUpUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.SmartValidator;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
public class SignUpHandler {
    private final SignUpUseCase uc;
    private final SmartValidator validator;

    public SignUpHandler(SignUpUseCase u, SmartValidator v) {
        this.uc = u;
        this.validator = v;
    }

    public Mono<ServerResponse> handle(ServerRequest req) {
        return req.bodyToMono(SignUpRequest.class)
                .switchIfEmpty(Mono.error(new BusinessException(ConstantBusinessException.MALFORMED_REQUEST)))
                .flatMap(b -> {
                    var errors = new BeanPropertyBindingResult(b, "signUp");
                    validator.validate(b, errors);
                    if (errors.hasErrors())
                        return Mono.error(new BusinessException(ConstantBusinessException.MALFORMED_REQUEST));

                    final String mid = req.headers().firstHeader("message-id");
                    final String headerXid = req.headers().firstHeader("x-request-id");
                    final String xid = (headerXid == null || headerXid.isBlank()) ? mid : headerXid;

                    var ctx = new ContextData(mid, xid);
                    return uc.execute(ctx, b.email(), b.password())
                            .then(ServerResponse.status(HttpStatus.CREATED)
                                    .headers(h -> h.add("x-request-id", xid))
                                    .build());
                });
    }
}
