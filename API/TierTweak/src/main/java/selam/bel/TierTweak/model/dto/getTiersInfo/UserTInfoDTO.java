package selam.bel.TierTweak.model.dto.getTiersInfo;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserTInfoDTO implements Serializable {
    private String name;
    private String surname;
    private String email;
}
