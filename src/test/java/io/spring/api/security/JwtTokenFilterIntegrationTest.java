package io.spring.api.security;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import io.spring.core.service.JwtService;
import io.spring.core.user.User;
import io.spring.core.user.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class JwtTokenFilterIntegrationTest {

  @Autowired private MockMvc mockMvc;
  @Autowired private UserRepository userRepository;
  @Autowired private JwtService jwtService;

  @Test
  void requestWithValidTokenSetsAuthentication() throws Exception {
    User user = new User("jwttest@test.com", "jwtfilteruser", "password123", "", "");
    userRepository.save(user);

    String token = jwtService.toToken(user);

    mockMvc
        .perform(get("/user").header("Authorization", "Token " + token))
        .andExpect(status().isOk());
  }

  @Test
  void requestWithInvalidTokenReturnsUnauthorized() throws Exception {
    mockMvc
        .perform(get("/user").header("Authorization", "Token invalidtoken"))
        .andExpect(status().isUnauthorized());
  }

  @Test
  void requestWithNoTokenToProtectedEndpointReturnsUnauthorized() throws Exception {
    mockMvc.perform(get("/user")).andExpect(status().isUnauthorized());
  }
}
