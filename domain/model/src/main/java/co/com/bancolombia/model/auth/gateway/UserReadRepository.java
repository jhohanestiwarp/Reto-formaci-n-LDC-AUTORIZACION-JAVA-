package co.com.bancolombia.model.auth.gateway;

import co.com.bancolombia.model.auth.model.User;
import reactor.core.publisher.Mono;
import java.util.UUID;

public interface UserReadRepository {
    Mono<User> findByEmail(String email);
    Mono<User> findById(UUID id);
}