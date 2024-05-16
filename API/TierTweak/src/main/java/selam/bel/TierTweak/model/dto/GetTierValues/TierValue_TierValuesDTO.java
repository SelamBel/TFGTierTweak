package selam.bel.TierTweak.model.dto.GetTierValues;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TierValue_TierValuesDTO {
    private String value;
    private Tier_TierValuesDTO ofTier;
}
