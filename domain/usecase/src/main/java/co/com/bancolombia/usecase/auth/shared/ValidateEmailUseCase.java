package co.com.bancolombia.usecase.auth.shared;

import co.com.bancolombia.model.auth.value.Email;

public final class ValidateEmailUseCase {
    public Email execute(String emailRaw) {
        return new Email(emailRaw);
    }
}
