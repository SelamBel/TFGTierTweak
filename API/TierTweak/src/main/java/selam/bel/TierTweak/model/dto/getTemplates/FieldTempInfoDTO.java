package selam.bel.TierTweak.model.dto.getTemplates;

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
    private Integer position;
    private String constraint;
    private Double weight;
    private String fieldType;
}
