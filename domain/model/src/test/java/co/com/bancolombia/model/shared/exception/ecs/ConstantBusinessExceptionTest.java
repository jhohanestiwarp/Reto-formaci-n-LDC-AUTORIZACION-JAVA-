package co.com.bancolombia.model.shared.exception.ecs;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.regex.Pattern;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class ConstantBusinessExceptionTest {

    static Stream<ConstantBusinessException> values() {
        return Stream.of(ConstantBusinessException.values());
    }

    @ParameterizedTest
    @MethodSource("values")
    void fieldsAreWellFormed(ConstantBusinessException c) {
        assertTrue(c.statusCode() >= 100 && c.statusCode() <= 599);
        assertNotNull(c.message());
        assertTrue(Pattern.compile("^[A-Z_0-9]+$").matcher(c.errorCode()).matches());
        assertTrue(c.logCode().startsWith("ECS-"));
        assertNotNull(c.internalMessage());
    }

    @ParameterizedTest
    @MethodSource("values")
    void httpMappingMatchesSpec(ConstantBusinessException c) {
        switch (c) {
            case INVALID_EMAIL_FORMAT, WEAK_PASSWORD, MALFORMED_REQUEST -> assertEquals(400, c.statusCode());
            case INVALID_CREDENTIALS -> assertEquals(401, c.statusCode());
            case USER_NOT_FOUND -> assertEquals(404, c.statusCode());
            case EMAIL_ALREADY_EXISTS -> assertEquals(409, c.statusCode());
            case UNEXPECTED_ERROR -> assertEquals(500, c.statusCode());
        }
    }
}
