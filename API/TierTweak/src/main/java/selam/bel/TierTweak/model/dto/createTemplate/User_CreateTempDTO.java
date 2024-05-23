package selam.bel.TierTweak.model.dto.createTemplate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class User_CreateTempDTO {
    private String email;
    private Template_CreateTempDTO template;
}
