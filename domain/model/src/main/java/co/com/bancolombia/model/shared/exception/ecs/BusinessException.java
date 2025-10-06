package co.com.bancolombia.model.shared.exception.ecs;

public class BusinessException extends BusinessExceptionECS {
    public BusinessException(ErrorManagement constant) {
        super(constant);
    }

    public BusinessException(ErrorManagement constant, Throwable cause) {
        super(constant, cause);
    }
}
