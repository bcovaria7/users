package com.example.user_api;

import com.example.user_api.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureTestDatabase
@AutoConfigureMockMvc(addFilters = false)
class UserApiApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private UserRepository userRepository;

	@Test
	void contextLoads() {
	}

	@Test
	void crearUsuario_exitoso() throws Exception {
		String json = """
        {
          "name": "Juan Rodriguez",
          "email": "juana@rodriguez.org",
          "password": "Password1",
          "phones": [
            { "number": "1234567", "citycode": "1", "contrycode": "57" }
          ]
        }
        """;

		mockMvc.perform(post("/api/users")
						.contentType(MediaType.APPLICATION_JSON)
						.content(json))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.id", notNullValue()))
				.andExpect(jsonPath("$.email", is("juana@rodriguez.org")))
				.andExpect(jsonPath("$.phones[0].number", is("1234567")));
	}

	@Test
	void crearUsuario_emailDuplicado_falla() throws Exception {
		// Preinsertamos usuario en la base
		userRepository.deleteAll();
		String json1 = """
        {
          "name": "Pedro",
          "email": "pedro@test.com",
          "password": "Password1",
          "phones": [
            { "number": "1234567", "citycode": "1", "contrycode": "57" }
          ]
        }
        """;
		mockMvc.perform(post("/api/users")
						.contentType(MediaType.APPLICATION_JSON)
						.content(json1))
				.andExpect(status().isCreated());

		// Intentamos crear otro con el mismo email
		String json2 = """
        {
          "name": "Maria",
          "email": "pedro@test.com",
          "password": "Password2",
          "phones": [
            { "number": "1234567", "citycode": "1", "contrycode": "57" }
          ]
        }
        """;
		mockMvc.perform(post("/api/users")
						.contentType(MediaType.APPLICATION_JSON)
						.content(json2))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.mensaje", containsString("Correo")));
	}
}

