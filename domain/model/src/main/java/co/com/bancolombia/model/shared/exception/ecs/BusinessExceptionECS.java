package co.com.bancolombia.model.shared.exception.ecs;

public class BusinessExceptionECS extends RuntimeException {
    private final ErrorManagement constant;

    public BusinessExceptionECS(ErrorManagement constant) {
        super(constant.message());
        this.constant = constant;
    }

    public BusinessExceptionECS(ErrorManagement constant, Throwable cause) {
        super(constant.message(), cause);
        this.constant = constant;
    }

    public ErrorManagement getConstant() {
        return constant;
    }
}
