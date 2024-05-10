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
public class TierGUserDTO implements Serializable {
    private List<TierValueGUserDTO> values;
    private String name;
    private LocalDateTime date_creation;
}
