package selam.bel.TierTweak.model.dto.GetUsers;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserGUserDTO implements Serializable {
    private String name;
    private String surname;
    private String email;
    private List<RoleGUserDTO> roles;
    private List<TemplateGUserDTO> templates;
    private List<TierGUserDTO> tiers;
}
