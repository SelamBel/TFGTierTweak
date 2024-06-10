//package selam.bel.TierTweak;
//
//import org.assertj.core.api.Assertions;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.test.web.client.TestRestTemplate;
//import org.springframework.http.HttpEntity;
//import org.springframework.http.HttpMethod;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import selam.bel.TierTweak.controller.TierTweakController;
//import selam.bel.TierTweak.model.dto.authentication.UserCreateDTO;
//import selam.bel.TierTweak.model.dto.authentication.UserLoginDTO;
//
//import java.util.Arrays;
//import java.util.Objects;
//import java.util.Random;
//
//@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
//class TierTweakApplicationTests {
//
//	private String baseUrl = "http://localhost:8080";
//	private String createAccountUrl = "/auth/signup";
//	private String loginUrl = "/auth/login";
//
//	@Autowired
//	private TestRestTemplate restTemplate;
//
//	/**
//	 * Test method for the account creation functionality.
//	 * This method creates a new UserCreateDTO object and sets the name, surname, email, password, and role IDs.
//	 * A random number is generated and used to create a unique surname and email for the new user.
//	 * It then creates an HttpEntity object with the UserCreateDTO object as the body.
//	 * A POST request is made to the account creation endpoint with the HttpEntity object as the request body.
//	 * The response is then checked to ensure that the status code is OK (200) and that the body contains the expected success message.
//	 *
//	 * @Test This annotation indicates that the method should be run as a test.
//	 */
//	@Test
//	void createNewAccount() {
//		Random rnd = new Random();
//		UserCreateDTO newUser = new UserCreateDTO();
//		int num = rnd.nextInt(10000);
//		newUser.setName("TestUser");
//		newUser.setSurname(String.valueOf(num));
//		newUser.setEmail("testuser" + num + "@example.com");
//		newUser.setPassword("pass");
//		newUser.setRoleIds(Arrays.asList(1L, 2L));
//
//		HttpEntity<UserCreateDTO> request = new HttpEntity<>(newUser);
//		ResponseEntity<String> response = restTemplate.exchange(baseUrl + createAccountUrl, HttpMethod.POST, request, String.class);
//		Assertions.assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
//		Assertions.assertThat(response.getBody()).contains("Usuario registrado correctamente");
//	}
//
//	/**
//	 * Test method for the login functionality.
//	 * This method creates a new UserLoginDTO object and sets the email and password.
//	 * It then creates an HttpEntity object with the UserLoginDTO object as the body.
//	 * A POST request is made to the login endpoint with the HttpEntity object as the request body.
//	 * The response is then checked to ensure that the status code is OK (200) and that the body starts with the expected token header.
//	 *
//	 * @Test This annotation indicates that the method should be run as a test.
//	 */
//	@Test
//	void login() {
//		UserLoginDTO newUser = new UserLoginDTO();
//		String tokenHeader = "eyJhbGciOiJIUzI1NiJ9";
//		newUser.setEmail("email1@example.com");
//		newUser.setPassword("pass");
//		HttpEntity<UserLoginDTO> request = new HttpEntity<>(newUser);
//		ResponseEntity<String> response = restTemplate.exchange(baseUrl + loginUrl, HttpMethod.POST, request, String.class);
//		Assertions.assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
//		Assertions.assertThat(Objects.requireNonNull(response.getBody()).startsWith(tokenHeader)).isTrue();
//	}
//}
