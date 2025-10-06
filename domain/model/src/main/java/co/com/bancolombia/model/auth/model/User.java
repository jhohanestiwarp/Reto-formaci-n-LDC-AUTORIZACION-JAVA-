package co.com.bancolombia.model.auth.model;

import co.com.bancolombia.model.auth.value.Email;
import co.com.bancolombia.model.auth.value.Password;

import java.util.UUID;

public record User(UUID id, Email email, Password password) {
}