package selam.bel.TierTweak.model.dto.createTier;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TierCreateTierDTO {
    private String name;
    private String userEmail;
    private String templateName;
    private String templateUserMail;
}
