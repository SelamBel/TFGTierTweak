package selam.bel.TierTweak.model.dto.GetUsers;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TemplateGUserDTO implements Serializable {
    private String name;
    private LocalDateTime date_creation;
    private List<TierGUserDTO> tiersMadeWithTemplate;
    private List<FieldGUserDTO> fields;
}
