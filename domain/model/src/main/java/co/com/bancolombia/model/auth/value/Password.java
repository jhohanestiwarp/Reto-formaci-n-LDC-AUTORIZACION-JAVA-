package co.com.bancolombia.model.auth.value;

import co.com.bancolombia.model.shared.exception.ecs.BusinessException;
import co.com.bancolombia.model.shared.exception.ecs.ConstantBusinessException;

public record Password(String value) {
    public Password {
        if (value == null || value.length() < 8) {
            throw new BusinessException(ConstantBusinessException.WEAK_PASSWORD);
        }
    }
}