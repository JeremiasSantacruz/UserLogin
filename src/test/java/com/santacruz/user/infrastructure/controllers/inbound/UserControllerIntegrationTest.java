package com.santacruz.user.infrastructure.controllers.inbound;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.hamcrest.Matchers.notNullValue;

@SpringBootTest
@AutoConfigureMockMvc
class UserControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void signUp_shouldReturn201_whenRequestIsValid() throws Exception {
        String userJson = "{" +
                "\"name\":\"Juan Perez\"," +
                "\"email\":\"juan@mail.com\"," +
                "\"password\":\"Password12\"," +
                "\"phones\":[{" +
                "\"number\":\"1234567\"," +
                "\"citycode\":\"1\"," +
                "\"countrycode\":\"57\"}]}";

        mockMvc.perform(post("/sign-up")
                .contentType(MediaType.APPLICATION_JSON)
                .content(userJson))
                .andExpect(status().isCreated());
    }

    @Test
    void signUpAndLogin_shouldReturnTokenAndLoginSuccessfully() throws Exception {
        String userJson = "{" +
                "\"name\":\"Juan Perez\"," +
                "\"email\":\"juane@mail.com\"," +
                "\"password\":\"Password12\"," +
                "\"phones\":[{" +
                "\"number\":\"1234567\"," +
                "\"citycode\":\"1\"," +
                "\"countrycode\":\"57\"}]}";

        // Realizar sign-up y extraer el token
        MvcResult signUpResult = mockMvc.perform(post("/sign-up")
                .contentType(MediaType.APPLICATION_JSON)
                .content(userJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.token", notNullValue()))
                .andReturn();

        String responseContent = signUpResult.getResponse().getContentAsString();
        String token = com.jayway.jsonpath.JsonPath.read(responseContent, "$.token");

        // Realizar login usando el token obtenido
        String loginJson = String.format("{\"token\":\"%s\"}", token);
        mockMvc.perform(post("/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(loginJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token", notNullValue()));
    }
}
