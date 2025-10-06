package co.com.bancolombia.model.auth.gateway;

import co.com.bancolombia.model.auth.model.User;
import reactor.core.publisher.Mono;

public interface UserWriteRepository {
    Mono<Void> save(User user);
}