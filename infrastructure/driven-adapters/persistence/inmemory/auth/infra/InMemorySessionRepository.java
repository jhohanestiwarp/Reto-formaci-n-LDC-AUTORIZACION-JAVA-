package com.reto.infrastructure.drivenadapters.persistence.inmemory.auth.infra;

import com.reto.domain.model.auth.gateway.SessionWriteRepository;
import reactor.core.publisher.Mono;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public final class InMemorySessionRepository implements SessionWriteRepository {
    private final Map<UUID, UUID> sessions = new ConcurrentHashMap<>();

    public Mono<Void> create(UUID sid, UUID uid) {
        sessions.put(sid, uid);
        return Mono.empty();
    }
}
