package io.spring;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
public class ApplicationContextSmokeTest {
  @Test
  void contextLoads() {
    // passes if the full application context starts without errors under Java 17
  }
}
