package selam.bel.TierTweak.dto.FieldType;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import selam.bel.TierTweak.model.entity.Field;

import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FieldTypeGetDTO implements Serializable {
    private Long id;
    private String fieldtype;
    private String constraint;
}
