package selam.bel.TierTweak.model.dto.GetUsers;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FieldGUserDTO implements Serializable {
    private String fieldname;
    private String constraint;
    private Double weight;
    private String fieldType;
}
