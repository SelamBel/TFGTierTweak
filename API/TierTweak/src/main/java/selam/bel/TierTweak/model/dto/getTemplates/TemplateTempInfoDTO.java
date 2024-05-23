package selam.bel.TierTweak.model.dto.getTemplates;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TemplateTempInfoDTO {

    private String name;
    private UserTempInfoDTO userCreator;
    private LocalDateTime date_creation;
    private List<FieldTempInfoDTO> fields;
}
