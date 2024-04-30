package selam.bel.TierTweak.dto.User;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import selam.bel.TierTweak.dto.Role.RoleGUserDTO;
import selam.bel.TierTweak.dto.Template.TemplateGUserDTO;
import selam.bel.TierTweak.dto.Tier.TierGUserDTO;

import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserGUserDTO implements Serializable {
    private String name;
    private String surname;
    private String email;
    private String password;
    private List<RoleGUserDTO> roles;
    private List<TemplateGUserDTO> templates;
    private List<TierGUserDTO> tiers;
}
