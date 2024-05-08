package selam.bel.TierTweak.dto.GetTierValues;

import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import selam.bel.TierTweak.model.entity.FieldType;
import selam.bel.TierTweak.model.entity.Template;
import selam.bel.TierTweak.model.entity.TierValue;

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
