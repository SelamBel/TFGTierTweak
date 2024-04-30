package selam.bel.TierTweak.dto.Tier;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import selam.bel.TierTweak.dto.Template.TemplateGUserDTO;
import selam.bel.TierTweak.dto.TierValue.TierValueGUserDTO;

import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TierGUserDTO implements Serializable {
    private List<TierValueGUserDTO> values;
}
