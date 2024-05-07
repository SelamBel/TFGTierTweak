package selam.bel.TierTweak.dto.GetTemplates;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import selam.bel.TierTweak.model.entity.FieldType;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class FieldTempInfoDTO {
    private String fieldname;
    private Double weight;
    private FieldTypeTempInfoDTO fieldType;
}
