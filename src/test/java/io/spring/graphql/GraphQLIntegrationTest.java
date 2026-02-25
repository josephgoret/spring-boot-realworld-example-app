package io.spring.graphql;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class GraphQLIntegrationTest {

  @Autowired private MockMvc mockMvc;

  @Test
  void graphqlEndpointReturnsValidResponse() throws Exception {
    String query = "{\"query\": \"{ tags }\"}";

    mockMvc
        .perform(post("/graphql").contentType(MediaType.APPLICATION_JSON).content(query))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.data").exists());
  }

  @Test
  void graphqlArticlesQueryReturnsValidResponse() throws Exception {
    String query = "{\"query\": \"{ articles(first: 1) { edges { node { slug title } } } }\"}";

    mockMvc
        .perform(post("/graphql").contentType(MediaType.APPLICATION_JSON).content(query))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.data.articles").exists());
  }
}
