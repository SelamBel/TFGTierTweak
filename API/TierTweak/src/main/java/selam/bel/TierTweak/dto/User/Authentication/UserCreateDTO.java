package selam.bel.TierTweak.dto.User.Authentication;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class UserCreateDTO implements Serializable {

    @NotBlank(message = "Escribe un nombre")
    @Schema(example = "Sel", description = "Nombre del usuario")
    private String name;

    @NotBlank(message = "Escribe tus apellidos")
    @Schema(example = "Bel", description = "Apellido del usuario")
    private String surname;

    @NotBlank(message = "Escribe un email")
    @Email
    @Schema(example = "selambel@outlook.es", description = "EMAIL del usuario")
    private String email;

    @NotBlank(message = "Escribe una contraseña")
    @Schema(example = "123456", description = "Contraseña del usuario")
    private String password;
}