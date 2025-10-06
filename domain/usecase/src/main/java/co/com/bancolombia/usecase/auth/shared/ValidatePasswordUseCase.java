package co.com.bancolombia.usecase.auth.shared;

import co.com.bancolombia.model.auth.value.Password;

public final class ValidatePasswordUseCase {
    public Password execute(String passwordRaw) {
        return new Password(passwordRaw);
    }
}
