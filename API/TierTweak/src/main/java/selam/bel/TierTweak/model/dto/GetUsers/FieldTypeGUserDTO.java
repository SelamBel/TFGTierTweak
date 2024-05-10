package selam.bel.TierTweak.model.dto.GetUsers;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FieldTypeGUserDTO implements Serializable {
    private String fieldtype;
    private String constraint;
}
