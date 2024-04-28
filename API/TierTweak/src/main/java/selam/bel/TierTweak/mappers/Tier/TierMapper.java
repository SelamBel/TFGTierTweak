package selam.bel.TierTweak.mappers.Tier;

import lombok.NoArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import selam.bel.TierTweak.dto.Tier.TierGetDTO;
import selam.bel.TierTweak.model.entity.Tier;

import java.util.List;

@Component
@NoArgsConstructor
public class TierMapper {

    @Autowired
    private ModelMapper modelMapper;

    public TierGetDTO toGetDTO(Tier tier) {
        return modelMapper.map(tier, TierGetDTO.class);
    }

    public Tier fromGetDTO(TierGetDTO tierGetDTO) {
        return modelMapper.map(tierGetDTO, Tier.class);
    }

    public List<TierGetDTO> toGetDTO(List<Tier> tierList) {
        return tierList.stream().map(this::toGetDTO).toList();
    }

    public List<Tier> fromGetDTO(List<TierGetDTO> tierGetDTOList) {
        return tierGetDTOList.stream().map(this::fromGetDTO).toList();
    }
}
