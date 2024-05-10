package selam.bel.TierTweak.mappers;

import lombok.NoArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import selam.bel.TierTweak.model.dto.GetTiersInfo.TierTInfoDTO;
import selam.bel.TierTweak.model.entity.Tier;

import java.util.List;

@Component
@NoArgsConstructor
public class TierMapper {

    @Autowired
    private ModelMapper modelMapper;

    //region ToTierInfoDTO
    public TierTInfoDTO toTInfoDTO(Tier tier) {
        return modelMapper.map(tier, TierTInfoDTO.class);
    }

    public Tier fromTInfoDTO(TierTInfoDTO tierTInfoDTO) {
        return modelMapper.map(tierTInfoDTO, Tier.class);
    }

    public List<TierTInfoDTO> toTInfoDTO(List<Tier> tierList) {
        return tierList.stream().map(this::toTInfoDTO).toList();
    }

    public List<Tier> fromTInfoDTO(List<TierTInfoDTO> tierTInfoDTOList) {
        return tierTInfoDTOList.stream().map(this::fromTInfoDTO).toList();
    }
    //endregion

}
