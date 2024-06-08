package selam.bel.TierTweak;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import selam.bel.TierTweak.controller.TierTweakController;
import selam.bel.TierTweak.model.dto.authentication.UserCreateDTO;
import selam.bel.TierTweak.model.dto.authentication.UserLoginDTO;

import java.util.Arrays;
import java.util.Objects;
import java.util.Random;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class TierTweakApplicationTests {

	private String baseUrl = "http://localhost:8080";
	private String createAccountUrl = "/auth/signup";
	private String loginUrl = "/auth/login";


	@Autowired
	private TestRestTemplate restTemplate;

	@Test
	void createNewAccount() {
		Random rnd = new Random();
		UserCreateDTO newUser = new UserCreateDTO();
		int num = rnd.nextInt(10000);
		newUser.setName("TestUser");
		newUser.setSurname(String.valueOf(num));
		newUser.setEmail("testuser" + num + "@example.com");
		newUser.setPassword("pass");
		newUser.setRoleIds(Arrays.asList(1L, 2L));

		HttpEntity<UserCreateDTO> request = new HttpEntity<>(newUser);
		ResponseEntity<String> response = restTemplate.exchange(baseUrl + createAccountUrl, HttpMethod.POST, request, String.class);
		Assertions.assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
		Assertions.assertThat(response.getBody()).contains("Usuario registrado correctamente");
	}

	@Test
	void login() {
		UserLoginDTO newUser = new UserLoginDTO();
		String tokenHeader = "eyJhbGciOiJIUzI1NiJ9";
		newUser.setEmail("email1@example.com");
		newUser.setPassword("pass");
		HttpEntity<UserLoginDTO> request = new HttpEntity<>(newUser);
		ResponseEntity<String> response = restTemplate.exchange(baseUrl + loginUrl, HttpMethod.POST, request, String.class);
		Assertions.assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
		Assertions.assertThat(Objects.requireNonNull(response.getBody()).startsWith(tokenHeader)).isTrue();
	}
}
