package selam.bel.TierTweak.model.dto.GetTemplates;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class FieldTempInfoDTO {
    private String fieldname;
    private Double weight;
    private FieldTypeTempInfoDTO fieldType;
}
