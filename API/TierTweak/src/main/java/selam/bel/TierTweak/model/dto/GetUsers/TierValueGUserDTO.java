package selam.bel.TierTweak.model.dto.GetUsers;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class TierValueGUserDTO implements Serializable {
    private String value;
    private FieldGUserDTO ofField;
}
