package co.com.bancolombia;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class MainApplicationTest {

  @Test
  void mainDoesNotThrow() {
    assertDoesNotThrow(() -> MainApplication.main(new String[]{
        "--spring.main.web-application-type=none"
    }));
  }
}
