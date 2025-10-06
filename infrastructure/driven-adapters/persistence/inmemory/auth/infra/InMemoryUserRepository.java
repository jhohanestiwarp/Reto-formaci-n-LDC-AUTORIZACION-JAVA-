package com.reto.infrastructure.drivenadapters.persistence.inmemory.auth.infra;

import com.reto.domain.model.auth.gateway.*;
import com.reto.domain.model.auth.model.*;
import reactor.core.publisher.Mono;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public final class InMemoryUserRepository implements UserReadRepository, UserWriteRepository {
    private final Map<String, User> byEmail = new ConcurrentHashMap<>();
    private final Map<UUID, User> byId = new ConcurrentHashMap<>();

    public Mono<User> findByEmail(String email) {
        return Mono.justOrEmpty(byEmail.get(email));
    }

    public Mono<User> findById(UUID id) {
        return Mono.justOrEmpty(byId.get(id));
    }

    public Mono<Void> save(User u) {
        byEmail.put(u.email().value(), u);
        byId.put(u.id(), u);
        return Mono.empty();
    }
}
