package selam.bel.TierTweak.model.dto.GetTierValues;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import selam.bel.TierTweak.model.entity.Field;
import selam.bel.TierTweak.model.entity.Tier;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TierValue_TierValuesDTO {
    private String value;
}
