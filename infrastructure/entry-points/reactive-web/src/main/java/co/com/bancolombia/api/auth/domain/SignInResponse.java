package co.com.bancolombia.api.auth.domain;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.UUID;

public record SignInResponse(@JsonProperty("session_id") UUID sessionId) {
}
