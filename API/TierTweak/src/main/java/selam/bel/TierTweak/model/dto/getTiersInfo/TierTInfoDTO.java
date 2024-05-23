package selam.bel.TierTweak.model.dto.getTiersInfo;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.io.Serializable;
import java.time.LocalDateTime;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TierTInfoDTO implements Serializable {
    private String name;
    private LocalDateTime date_creation;
    private UserTInfoDTO userCreator;
    private TemplateTInfoDTO madeWithTemplate;
}
