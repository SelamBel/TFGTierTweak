package selam.bel.TierTweak.model.dto.GetTierValues;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import selam.bel.TierTweak.model.entity.Field;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class FieldType_TierValuesDTO {
    private String fieldtype;
    private String constraint;
}
