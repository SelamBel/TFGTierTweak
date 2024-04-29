package selam.bel.TierTweak.dto.Field;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import selam.bel.TierTweak.dto.FieldType.FieldTypeGUserDTO;
import selam.bel.TierTweak.dto.Template.TemplateGUserDTO;
import selam.bel.TierTweak.dto.TierValue.TierValueGUserDTO;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FieldGUserDTO {
    private String fieldname;
    private Double weight;
    private FieldTypeGUserDTO fieldType;
}
