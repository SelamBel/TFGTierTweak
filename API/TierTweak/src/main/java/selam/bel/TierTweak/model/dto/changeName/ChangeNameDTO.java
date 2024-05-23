package selam.bel.TierTweak.model.dto.changeName;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ChangeNameDTO {
    private String mail;
    private String name;
    private String newName;
}
