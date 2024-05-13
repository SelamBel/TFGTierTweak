package selam.bel.TierTweak.model.dto.ChangeTierName;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ChangeTierNameDTO {
    private String mail;
    private String name;
    private String newName;
}
