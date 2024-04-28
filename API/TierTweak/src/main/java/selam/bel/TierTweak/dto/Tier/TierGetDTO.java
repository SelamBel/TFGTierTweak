package selam.bel.TierTweak.dto.Tier;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import selam.bel.TierTweak.model.entity.Template;
import selam.bel.TierTweak.model.entity.TierValue;
import selam.bel.TierTweak.model.entity.User;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TierGetDTO {
    private Long id;
    private Long id_template;
    private User userCreator;
    private Template madeWithTemplate;
    private List<TierValue> values;
}
