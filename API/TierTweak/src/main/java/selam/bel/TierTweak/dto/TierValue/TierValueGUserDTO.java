package selam.bel.TierTweak.dto.TierValue;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import selam.bel.TierTweak.dto.Field.FieldGUserDTO;
import selam.bel.TierTweak.dto.Tier.TierGUserDTO;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class TierValueGUserDTO {
    private String value;
    private FieldGUserDTO ofField;
}
