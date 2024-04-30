package selam.bel.TierTweak.dto.TierValue;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import selam.bel.TierTweak.dto.Field.FieldGUserDTO;
import selam.bel.TierTweak.dto.Tier.TierGUserDTO;

import java.io.Serializable;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class TierValueGUserDTO implements Serializable {
    private String value;
    private FieldGUserDTO ofField;
}
