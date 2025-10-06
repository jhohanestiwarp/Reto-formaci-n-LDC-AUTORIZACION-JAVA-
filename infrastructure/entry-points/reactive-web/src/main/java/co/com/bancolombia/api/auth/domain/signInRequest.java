package co.com.bancolombia.api.auth.domain;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record signInRequest(@NotBlank @Email String email, @NotBlank String password) {
}
