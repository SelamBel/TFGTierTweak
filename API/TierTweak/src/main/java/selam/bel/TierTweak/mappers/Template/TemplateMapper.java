package selam.bel.TierTweak.mappers.Template;

import lombok.NoArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import selam.bel.TierTweak.dto.Template.TemplateGUserDTO;
import selam.bel.TierTweak.model.entity.Template;

import java.util.List;

@Component
@NoArgsConstructor
public class TemplateMapper {

    @Autowired
    private ModelMapper modelMapper;

    public TemplateGUserDTO toGetDTO(Template template) {
        return modelMapper.map(template, TemplateGUserDTO.class);
    }

    public Template fromGetDTO(TemplateGUserDTO templateGUserDTO) {
        return modelMapper.map(templateGUserDTO, Template.class);
    }

    public List<TemplateGUserDTO> toGetDTO(List<Template> templateList) {
        return templateList.stream().map(this::toGetDTO).toList();
    }

    public List<Template> fromGetDTO(List<TemplateGUserDTO> templateGUserDTOList) {
        return templateGUserDTOList.stream().map(this::fromGetDTO).toList();
    }
}
