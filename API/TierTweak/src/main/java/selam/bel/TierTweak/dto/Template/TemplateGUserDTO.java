package selam.bel.TierTweak.dto.Template;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import selam.bel.TierTweak.dto.Field.FieldGUserDTO;
import selam.bel.TierTweak.dto.Tier.TierGUserDTO;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TemplateGUserDTO implements Serializable {
    private String name;
    private LocalDateTime date_creation;
    private List<TierGUserDTO> tiersMadeWithTemplate;
    private List<FieldGUserDTO> fields;
}
