package co.com.bancolombia.model.auth.gateway;

import reactor.core.publisher.Mono;
import java.util.UUID;

public interface SessionWriteRepository {
    Mono<Void> create(UUID sessionId, UUID userId);
}