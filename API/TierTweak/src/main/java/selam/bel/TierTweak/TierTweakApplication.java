package selam.bel.TierTweak;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class TierTweakApplication {

	public static void main(String[] args) {
		SpringApplication.run(TierTweakApplication.class, args);
	}

	@Bean
	public ModelMapper modelMapper() {
		return new ModelMapper();
	}

	@Bean
	public OpenAPI customOpenAPI()
	{
		return new OpenAPI()
				.components(new Components())
				.info(new Info().title("TierTweak API")
						.description("TFG de Selam Bel Jer")
						.contact(new Contact()
								.name("Selam Bel")
								.email("SealmBelJer@outlook.es")
								.url("https://github.com/SelamBel"))
						.version("1.0"));
	}

}
