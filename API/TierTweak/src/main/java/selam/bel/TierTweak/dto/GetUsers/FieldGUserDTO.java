package selam.bel.TierTweak.dto.GetUsers;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import selam.bel.TierTweak.dto.GetUsers.FieldTypeGUserDTO;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FieldGUserDTO implements Serializable {
    private String fieldname;
    private Double weight;
    private FieldTypeGUserDTO fieldType;
}
