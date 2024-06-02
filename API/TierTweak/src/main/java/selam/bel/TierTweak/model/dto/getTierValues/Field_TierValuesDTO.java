package selam.bel.TierTweak.model.dto.getTierValues;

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
    private Integer position;
    private String constraint;
    private Double weight;
    private String fieldType;
    private List<TierValue_TierValuesDTO> fieldValues;
}
