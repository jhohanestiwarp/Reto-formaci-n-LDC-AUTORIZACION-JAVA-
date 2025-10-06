package co.com.bancolombia.model.shared.exception.ecs;

public enum ConstantBusinessException implements ErrorManagement {
    INVALID_EMAIL_FORMAT(400, "Formato de email inválido", "AUTH_001", "Email no cumple patrón", "ECS-AUTH-001"),
    WEAK_PASSWORD(400, "Contraseña demasiado corta", "AUTH_002", "Longitud mínima 8", "ECS-AUTH-002"),
    EMAIL_ALREADY_EXISTS(409, "El email ya existe", "AUTH_003", "Índice UNIQUE de email", "ECS-AUTH-003"),
    USER_NOT_FOUND(404, "Usuario no encontrado", "AUTH_004", "No existe usuario con email", "ECS-AUTH-004"),
    INVALID_CREDENTIALS(401, "Credenciales inválidas", "AUTH_005", "Password no coincide", "ECS-AUTH-005"),
    MALFORMED_REQUEST(400, "Solicitud inválida", "GEN_001", "Body/headers inválidos", "ECS-GEN-001"),
    UNEXPECTED_ERROR(500, "Error inesperado", "GEN_999", "Excepción no controlada", "ECS-GEN-999");

    private final int statusCode;
    private final String message;
    private final String errorCode;
    private final String internalMessage;
    private final String logCode;

    ConstantBusinessException(int statusCode, String message, String errorCode, String internalMessage, String logCode) {
        this.statusCode = statusCode;
        this.message = message;
        this.errorCode = errorCode;
        this.internalMessage = internalMessage;
        this.logCode = logCode;
    }

    public int statusCode() {
        return statusCode;
    }

    public String message() {
        return message;
    }

    public String errorCode() {
        return errorCode;
    }

    public String internalMessage() {
        return internalMessage;
    }

    public String logCode() {
        return logCode;
    }
}
