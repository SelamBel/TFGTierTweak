package selam.bel.TierTweak.model.dto.CreateTemplate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Field_CreateTempDTO {
    private String fieldName;
    private Double weight;
    private String fieldType;
    private String constraint;
}
