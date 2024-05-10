package selam.bel.TierTweak.model.dto.Authentication;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class UserCreateDTO implements Serializable {

    @NotEmpty(message = "Escribe un nombre")
    @Schema(example = "Sel", description = "Nombre del usuario")
    private String name;

    @NotEmpty(message = "Escribe tus apellidos")
    @Schema(example = "Bel", description = "Apellido del usuario")
    private String surname;

    @NotEmpty(message = "Escribe un email")
    @Email(message = "Email no válido")
    @Schema(example = "selambel@outlook.es", description = "EMAIL del usuario")
    private String email;

    @NotEmpty(message = "Escribe una contraseña")
    @Schema(example = "123456", description = "Contraseña del usuario")
    private String password;

    @NotEmpty(message = "Escribe mínimo un rol")
    @Schema(example = "[1/2]", description = "Contraseña del usuario")
    private List<Long> roleIds;
}