package co.com.bancolombia.model.shared.exception.ecs;

public interface ErrorManagement {
    int statusCode();
    String message();
    String errorCode();
    String internalMessage();
    String logCode();
}
