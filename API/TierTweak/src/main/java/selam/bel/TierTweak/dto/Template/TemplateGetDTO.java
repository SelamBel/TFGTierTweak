package selam.bel.TierTweak.dto.Template;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import selam.bel.TierTweak.model.entity.Field;
import selam.bel.TierTweak.model.entity.Tier;
import selam.bel.TierTweak.model.entity.User;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TemplateGetDTO {

    private Long id;
    private String name;
    private LocalDateTime date_creation;
    private User userCreator;
    private List<Tier> tiersMadeWithTemplate;
    private List<Field> fields;
}
