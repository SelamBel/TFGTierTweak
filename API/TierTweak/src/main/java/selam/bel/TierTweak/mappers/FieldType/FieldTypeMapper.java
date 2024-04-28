package selam.bel.TierTweak.mappers.FieldType;

import lombok.NoArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import selam.bel.TierTweak.dto.FieldType.FieldTypeGetDTO;
import selam.bel.TierTweak.model.entity.FieldType;

import java.util.List;

@Component
@NoArgsConstructor
public class FieldTypeMapper {
    @Autowired
    private ModelMapper modelMapper;

    public FieldTypeGetDTO toGetDTO(FieldType fieldType) {
        return modelMapper.map(fieldType, FieldTypeGetDTO.class);
    }

    public FieldType fromGetDTO(FieldTypeGetDTO fieldTypeGetDTO) {
        return modelMapper.map(fieldTypeGetDTO, FieldType.class);
    }

    public List<FieldTypeGetDTO> toGetDTO(List<FieldType> fieldTypeList) {
        return fieldTypeList.stream().map(this::toGetDTO).toList();
    }

    public List<FieldType> fromGetDTO(List<FieldTypeGetDTO> fieldTypeGetDTOList) {
        return fieldTypeGetDTOList.stream().map(this::fromGetDTO).toList();
    }
}
