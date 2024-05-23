package selam.bel.TierTweak.mappers;

import lombok.NoArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import selam.bel.TierTweak.model.dto.getTierValues.Field_TierValuesDTO;
import selam.bel.TierTweak.model.entity.Field;

import java.util.List;

@Component
@NoArgsConstructor
public class FieldMapper {
    @Autowired
    private ModelMapper modelMapper;

    public Field_TierValuesDTO tofieldTierValuesDTO(Field field) {
        return modelMapper.map(field, Field_TierValuesDTO.class);
    }

    public Field fromTierValueGFieldValDTO(Field_TierValuesDTO fieldTierValuesDTO) {
        return modelMapper.map(fieldTierValuesDTO, Field.class);
    }

    public List<Field_TierValuesDTO> tofieldTierValuesDTO(List<Field> field) {
        return field.stream().map(this::tofieldTierValuesDTO).toList();
    }

    public List<Field> fromTierValueGFieldValDTO(List<Field_TierValuesDTO> fieldTierValuesDTO) {
        return fieldTierValuesDTO.stream().map(this::fromTierValueGFieldValDTO).toList();
    }


}
