package selam.bel.TierTweak.model.dto.Authentication;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserLoginDTO implements Serializable {

    @NotBlank(message = "Escribe un email")
    @Schema(example = "selambel@outlook.es", description = "EMAIL de usuario")
    private String email;

    @NotBlank(message = "Escribe una contraseña")
    @Schema(example = "123456", description = "Contraseña del usuario")
    private String password;
}
