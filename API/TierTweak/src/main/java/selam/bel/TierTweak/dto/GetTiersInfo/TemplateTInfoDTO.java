package selam.bel.TierTweak.dto.GetTiersInfo;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TemplateTInfoDTO {
    private String name;
    private LocalDateTime date_creation;
    private UserTInfoDTO userCreator;
}
