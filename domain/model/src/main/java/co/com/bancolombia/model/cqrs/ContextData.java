package co.com.bancolombia.model.cqrs;

public record ContextData(String messageId, String xRequestId) {
}
