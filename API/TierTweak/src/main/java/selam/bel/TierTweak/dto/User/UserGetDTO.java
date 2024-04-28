package selam.bel.TierTweak.dto.User;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import selam.bel.TierTweak.model.entity.Template;
import selam.bel.TierTweak.model.entity.Tier;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserGetDTO {
    private Long id;
    private String name;
    private String surname;
    private String email;
    private String password;
    private List<Template> templates;
    private List<Tier> tiers;
}
