package selam.bel.TierTweak.model.dto.GetTierValues;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Field_TierValuesDTO {
    private String fieldname;
    private Double weight;
    private FieldType_TierValuesDTO fieldType;
    private List<TierValue_TierValuesDTO> fieldValues;
}
