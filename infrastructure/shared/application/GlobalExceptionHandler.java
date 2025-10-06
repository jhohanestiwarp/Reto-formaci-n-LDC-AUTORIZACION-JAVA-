package com.reto.infraestructure.reactiveweb.shared.application;

import java.nio.charset.StandardCharsets;

import
        org.springframework.core.annotation.Order;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import
        org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebExceptionHandler;

import com.reto.domain.model.shared.exception.ecs.BusinessException;
import com.reto.domain.model.shared.exception.ecs.ConstantBusinessException;
import com.reto.domain.model.shared.exception.ecs.ErrorManagement;
import com.reto.entrypoints.reactiveweb.shared.domain.ErrorResponse;
import com.reto.infraestructure.reactiveweb.shared.helpers.ecs.EcsLogEvent;
import com.reto.infraestructure.reactiveweb.shared.helpers.ecs.EcsLogger;

import reactor.core.publisher.Mono;

@Component
@Order(-2)
public class GlobalExceptionHandler implements WebExceptionHandler {
    private final EcsLogger ecs = EcsLogger.get();

    @Override
    public Mono<Void> handle(ServerWebExchange exchange, Throwable ex) {
        ErrorManagement c = ConstantBusinessException.UNEXPECTED_ERROR;
        if (ex instanceof BusinessException be) c = be.getConstant();
        final String mid = exchange.getRequest().getHeaders().getFirst("message-id");
        final String headerXid = exchange.getRequest().getHeaders().getFirst("x-request-id");
        final String xid = (headerXid == null || headerXid.isBlank()) ? mid : headerXid;

        ecs.error(EcsLogEvent.builder()
                .logCode(c.logCode())
                .httpStatus(c.status().value())
                .errorCode(c.errorCode())
                .internalMessage(c.internalMessage())
                .path(exchange.getRequest().getPath().value())
                .messageId(mid)
                .xRequestId(xid)
                .build(), ex);

        var body = new ErrorResponse(c.errorCode(), c.message());
        exchange.getResponse().setStatusCode(c.status());
        exchange.getResponse().getHeaders().setContentType(MediaType.APPLICATION_JSON);
        if (xid != null) exchange.getResponse().getHeaders().set("x-request-id", xid);
        var buf = exchange.getResponse().bufferFactory().wrap(json(body));
        return exchange.getResponse().writeWith(Mono.just(buf));
    }

    private byte[] json(Object o) {
        try {
            return new com.fasterxml.jackson.databind.ObjectMapper().writeValueAsBytes(o);
        } catch (Exception e) {
            String fallback = "{\"code\":\"GEN_999\",\"message\":\"Error serializando\"}";
            return fallback.getBytes(StandardCharsets.UTF_8);
        }
    }
}