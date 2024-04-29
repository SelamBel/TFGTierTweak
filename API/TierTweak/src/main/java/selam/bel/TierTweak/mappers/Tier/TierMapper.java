package selam.bel.TierTweak.mappers.Tier;

import lombok.NoArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import selam.bel.TierTweak.dto.Tier.TierGUserDTO;
import selam.bel.TierTweak.model.entity.Tier;

import java.util.List;

@Component
@NoArgsConstructor
public class TierMapper {

    @Autowired
    private ModelMapper modelMapper;

    public TierGUserDTO toGetDTO(Tier tier) {
        return modelMapper.map(tier, TierGUserDTO.class);
    }

    public Tier fromGetDTO(TierGUserDTO tierGUserDTO) {
        return modelMapper.map(tierGUserDTO, Tier.class);
    }

    public List<TierGUserDTO> toGetDTO(List<Tier> tierList) {
        return tierList.stream().map(this::toGetDTO).toList();
    }

    public List<Tier> fromGetDTO(List<TierGUserDTO> tierGUserDTOList) {
        return tierGUserDTOList.stream().map(this::fromGetDTO).toList();
    }
}
