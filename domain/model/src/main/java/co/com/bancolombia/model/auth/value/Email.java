package co.com.bancolombia.model.auth.value;

import co.com.bancolombia.model.shared.exception.ecs.BusinessException;
import co.com.bancolombia.model.shared.exception.ecs.ConstantBusinessException;
import java.util.regex.Pattern;

public record Email(String value) {
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[^@\\n]+@[^@\\n]+\\.[^@\\n]+$");
    public Email {
        if (value == null || !EMAIL_PATTERN.matcher(value).matches()) {
            throw new BusinessException(ConstantBusinessException.INVALID_EMAIL_FORMAT);
        }
    }
}