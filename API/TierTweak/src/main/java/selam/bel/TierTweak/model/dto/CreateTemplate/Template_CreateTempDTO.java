package selam.bel.TierTweak.model.dto.CreateTemplate;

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
public class Template_CreateTempDTO {
    private String name;
    private LocalDateTime date_creation;
    private List<Field_CreateTempDTO> fields;
}
