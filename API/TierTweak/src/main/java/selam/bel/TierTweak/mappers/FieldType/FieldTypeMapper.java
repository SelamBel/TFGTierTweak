package selam.bel.TierTweak.mappers.FieldType;

import lombok.NoArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import selam.bel.TierTweak.dto.FieldType.FieldTypeGUserDTO;
import selam.bel.TierTweak.model.entity.FieldType;

import java.util.List;

@Component
@NoArgsConstructor
public class FieldTypeMapper {
    @Autowired
    private ModelMapper modelMapper;

    public FieldTypeGUserDTO toGetDTO(FieldType fieldType) {
        return modelMapper.map(fieldType, FieldTypeGUserDTO.class);
    }

    public FieldType fromGetDTO(FieldTypeGUserDTO fieldTypeGUserDTO) {
        return modelMapper.map(fieldTypeGUserDTO, FieldType.class);
    }

    public List<FieldTypeGUserDTO> toGetDTO(List<FieldType> fieldTypeList) {
        return fieldTypeList.stream().map(this::toGetDTO).toList();
    }

    public List<FieldType> fromGetDTO(List<FieldTypeGUserDTO> fieldTypeGUserDTOList) {
        return fieldTypeGUserDTOList.stream().map(this::fromGetDTO).toList();
    }
}
