package selam.bel.TierTweak.model.dto.getTierValues;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Tier_TierValuesDTO {
    private String name;
    private LocalDateTime date_creation;
}
