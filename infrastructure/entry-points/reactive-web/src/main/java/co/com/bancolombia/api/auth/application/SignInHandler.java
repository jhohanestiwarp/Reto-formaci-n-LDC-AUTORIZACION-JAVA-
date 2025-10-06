package co.com.bancolombia.api.auth.application;

import co.com.bancolombia.api.auth.domain.signInRequest;
import co.com.bancolombia.api.auth.domain.SignInResponse;
import co.com.bancolombia.model.cqrs.ContextData;
import co.com.bancolombia.model.shared.exception.ecs.BusinessException;
import co.com.bancolombia.model.shared.exception.ecs.ConstantBusinessException;
import co.com.bancolombia.usecase.auth.signin.SignInUseCase;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.SmartValidator;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
public class SignInHandler {
    private final SignInUseCase uc;
    private final SmartValidator validator;

    public SignInHandler(SignInUseCase u, SmartValidator v) {
        this.uc = u;
        this.validator = v;
    }

    public Mono<ServerResponse> handle(ServerRequest req) {
        return req.bodyToMono(signInRequest.class)
                .switchIfEmpty(Mono.error(new BusinessException(ConstantBusinessException.MALFORMED_REQUEST)))
                .flatMap(b -> {
                    var errors = new BeanPropertyBindingResult(b, "signIn");
                    validator.validate(b, errors);
                    if (errors.hasErrors())
                        return Mono.error(new BusinessException(ConstantBusinessException.MALFORMED_REQUEST));

                    final String mid = req.headers().firstHeader("message-id");
                    final String headerXid = req.headers().firstHeader("x-request-id");
                    final String xid = (headerXid == null || headerXid.isBlank()) ? mid : headerXid;

                    var ctx = new ContextData(mid, xid);
                    return uc.execute(ctx, b.email(), b.password())
                            .flatMap(id -> ServerResponse.ok()
                                    .contentType(MediaType.APPLICATION_JSON)
                                    .headers(h -> h.add("x-request-id", xid))
                                    .bodyValue(new SignInResponse(id)));
                });
    }
}
